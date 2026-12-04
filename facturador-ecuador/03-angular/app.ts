import { Component, inject, signal } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { FormArray, FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { forkJoin } from 'rxjs';
import { SesionService } from './sesion.service';
import { ConfiguracionPanel } from './configuracion-panel';
import { MonitorPanel } from './monitor-panel';
import { HistorialPanel } from './historial-panel';
import { ClientesPanel } from './clientes-panel';
import { ProductosPanel } from './productos-panel';
import { FacturacionService } from './facturacion.service';
import { Borrador, Cliente, EmisionSolicitud, FacturaEmitida, decimalValido, Producto, Solicitud, Totales, usd } from './modelos';

@Component({
  selector: 'app-trabajo', standalone: true, imports: [ReactiveFormsModule, ClientesPanel, ProductosPanel, HistorialPanel, MonitorPanel, ConfiguracionPanel],
  templateUrl: './app.html', styleUrl: './app.css',
})
export class App {
  private readonly api = inject(FacturacionService);
  readonly sesion = inject(SesionService);
  readonly vista = signal<'factura' | 'clientes' | 'productos' | 'historial' | 'monitor' | 'configuracion'>('factura');
  readonly productos = signal<Producto[]>([]);
  readonly clientes = signal<Cliente[]>([]);
  readonly ocupado = signal(false);
  readonly listo = signal(false);
  readonly error = signal('');
  readonly mensaje = signal('');
  readonly totales = signal<Totales | null>(null);
  readonly id = signal<number | null>(null);
  readonly version = signal<number | null>(null);
  readonly usd = usd;
  readonly guardado = signal(false);
  readonly confirmado = signal(false);
  readonly emitida = signal<FacturaEmitida | null>(null);
  readonly pendiente = signal<EmisionSolicitud | null>(null);
  readonly formaPago = new FormControl('DEMO_TRANSFERENCIA', { nonNullable: true });
  readonly plazoDias = new FormControl(0, { nonNullable: true });
  readonly consulta = new FormControl('', { nonNullable: true });

  crearLinea(productoId = 0, cantidad = '1', descuento = '0') {
    return new FormGroup({
      productoId: new FormControl(productoId, { nonNullable: true, validators: [Validators.min(1)] }),
      cantidad: new FormControl(cantidad, { nonNullable: true }),
      descuento: new FormControl(descuento, { nonNullable: true }),
    });
  }

  // FormArray conserva un grupo por cada detalle que el operador añade.
  readonly detalles = new FormArray([this.crearLinea()]);
  readonly formulario = new FormGroup({
    clienteId: new FormControl(0, { nonNullable: true, validators: [Validators.min(1)] }),
    fecha: new FormControl('2026-12-04', { nonNullable: true, validators: [Validators.required] }),
    detalles: this.detalles,
  });

  constructor() {
    this.formulario.valueChanges.subscribe(() => {
      // Una modificación invalida la vista previa: nunca mostramos un total obsoleto como definitivo.
      this.totales.set(null);
      this.guardado.set(false);
      this.confirmado.set(false);
      this.mensaje.set('');
    });
    this.cargarCatalogos();
  }

  cargarCatalogos(): void {
    this.ocupado.set(true);
    this.error.set('');
    forkJoin({ productos: this.api.productos(), clientes: this.api.clientes() }).subscribe({
      next: ({ productos, clientes }) => {
        this.productos.set(productos);
        this.clientes.set(clientes);
        if (!this.listo()) {
          this.formulario.controls.clienteId.setValue(clientes[0]?.id ?? 0);
          this.detalles.at(0).controls.productoId.setValue(productos[0]?.id ?? 0);
        }
        this.listo.set(true);
        this.ocupado.set(false);
      },
      error: e => this.fallar(e),
    });
  }

  navegar(vista: 'factura' | 'clientes' | 'productos' | 'historial' | 'monitor' | 'configuracion'): void {
    if (this.ocupado() || this.pendiente() || vista === this.vista()) return;
    if ((vista === 'clientes' || vista === 'productos' || vista === 'configuracion') && this.sesion.usuario()?.rol !== 'ADMIN') return;
    this.vista.set(vista);
    if (vista === 'factura') {
      // Los maestros pudieron cambiar: conservar entradas, invalidar importes y recargar opciones.
      this.totales.set(null);
      this.guardado.set(false);
      this.confirmado.set(false);
      this.mensaje.set('');
      this.cargarCatalogos();
    }
  }

  agregar(): void {
    if (this.detalles.length < 100) this.detalles.push(this.crearLinea(this.productos()[0]?.id ?? 0));
  }
  quitar(i: number): void {
    if (this.detalles.length > 1) this.detalles.removeAt(i);
  }

  private solicitud(): Solicitud | null {
    this.error.set('');
    this.formulario.markAllAsTouched();
    const datos = this.formulario.getRawValue();
    if (this.formulario.invalid || datos.detalles.some(d =>
      !decimalValido(d.cantidad, 6) || Number(d.cantidad) <= 0 || !decimalValido(d.descuento, 2))) {
      this.error.set('Selecciona cliente y productos; usa cantidades positivas y descuentos válidos.');
      return null;
    }
    return { fecha: datos.fecha, detalles: datos.detalles };
  }

  calcular(): void {
    const solicitud = this.solicitud();
    if (!solicitud || this.ocupado() || this.pendiente() || this.emitida()) return;
    this.ocupado.set(true);
    this.api.calcular(solicitud).subscribe({
      next: resultado => {
        this.totales.set(resultado.totales);
        this.mensaje.set('Importes calculados por el servidor. No se emitió ningún documento.');
        this.ocupado.set(false);
      },
      error: e => this.fallar(e),
    });
  }

  guardar(): void {
    const solicitud = this.solicitud();
    if (!solicitud || this.ocupado() || this.pendiente() || this.emitida()) return;
    this.ocupado.set(true);
    // El backend vuelve a calcular todo en la transacción de guardado.
    this.api.guardar({ ...solicitud, clienteId: this.formulario.controls.clienteId.value,
      version: this.version() ?? undefined }, this.id()).subscribe({
      next: borrador => this.mostrar(borrador),
      error: e => this.fallar(e),
    });
  }

  cargar(): void {
    const id = Number(this.consulta.value);
    if (!Number.isSafeInteger(id) || id <= 0 || this.ocupado()) {
      this.error.set('Introduce un identificador de borrador válido.');
      return;
    }
    this.ocupado.set(true);
    this.error.set('');
    this.api.obtener(id).subscribe({
      next: borrador => this.mostrar(borrador),
      error: e => this.fallar(e),
    });
  }

  nuevo(): void {
    if (this.ocupado() || this.pendiente()) return;
    this.emitida.set(null);
    this.guardado.set(false);
    this.confirmado.set(false);
    this.mensaje.set('');
    this.id.set(null);
    this.version.set(null);
    this.detalles.clear();
    this.detalles.push(this.crearLinea(this.productos()[0]?.id ?? 0));
    this.formulario.controls.clienteId.setValue(this.clientes()[0]?.id ?? 0);
    this.formulario.controls.fecha.setValue('2026-12-04');
    this.error.set('');
    this.totales.set(null);
  }

  private mostrar(borrador: Borrador): void {
    this.emitida.set(null);
    this.id.set(borrador.id);
    this.version.set(borrador.version);
    this.consulta.setValue(String(borrador.id));
    this.formulario.patchValue({ clienteId: borrador.clienteId, fecha: borrador.fecha });
    this.detalles.clear();
    for (const d of borrador.detalles) {
      this.detalles.push(this.crearLinea(d.productoId, String(d.cantidad), String(d.descuento)));
    }
    this.totales.set(borrador);
    this.guardado.set(true);
    this.mensaje.set('Borrador ' + borrador.id + ' guardado en PostgreSQL · versión ' + borrador.version);
    this.ocupado.set(false);
  }

  emitir(): void {
    const id = this.id(), version = this.version();
    if (id === null || version === null || this.ocupado() || this.emitida()) return;
    let solicitud = this.pendiente();
    if (!solicitud) {
      if (!this.guardado() || !this.confirmado()) return;
      const plazo = this.plazoDias.value;
      if (!Number.isInteger(plazo) || plazo < 0 || plazo > 365) {
        this.error.set('Plazo inválido: 0 a 365 días.');
        return;
      }
      solicitud = { version, claveSolicitud: crypto.randomUUID(),
        formaPago: this.formaPago.value, plazoDias: plazo };
      this.pendiente.set(solicitud);
    }
    // Reutilizar la misma UUID si se perdió la respuesta. No crear otra factura.
    this.ocupado.set(true);
    this.error.set('');
    this.api.emitir(id, solicitud).subscribe({
      next: factura => this.mostrarEmitida(factura),
      error: e => {
        this.ocupado.set(false);
        if (e.status === 400) {
          this.pendiente.set(null);
          this.error.set(e.error?.mensaje ?? 'Solicitud inválida.');
        } else {
          this.error.set('Resultado no confirmado. Consulta el comprobante o reintenta con la misma clave.');
        }
      },
    });
  }

  consultarEmision(): void {
    const id = this.id();
    if (id === null || !this.pendiente() || this.ocupado()) return;
    this.ocupado.set(true);
    this.api.factura(id).subscribe({
      next: factura => this.mostrarEmitida(factura),
      error: e => {
        this.ocupado.set(false);
        if (e.status === 404) {
          // El GET no confirma que una petición anterior haya terminado.
          this.error.set('Aún no hay comprobante confirmado. Reintenta con la misma clave.');
        } else this.error.set('Consulta sin resultado. Conserva la solicitud original.');
      },
    });
  }

  private mostrarEmitida(factura: FacturaEmitida): void {
    this.emitida.set(factura);
    this.pendiente.set(null);
    this.guardado.set(false);
    this.confirmado.set(false);
    this.ocupado.set(false);
    this.error.set('');
    this.mensaje.set('Comprobante local registrado: ' + factura.numero);
  }

  private fallar(e: HttpErrorResponse): void {
    this.error.set(e.status === 409 ? 'Conflicto de versión. Carga el borrador antes de editar de nuevo.'
      : e.error?.mensaje ?? 'No se pudo completar la operación. Comprueba el backend.');
    this.ocupado.set(false);
  }
}
