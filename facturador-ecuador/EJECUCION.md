# Ejecutar una copia de estudio en Windows

Este documento es de consulta. CodeTrace no ejecuta el facturador: abre su fuente para reconstruirla. Copia el proyecto fuera de su caché de referencias antes de compilarlo. No uses datos reales. No es un facturador certificado.

## 1. Preparar herramientas

- Java 21 y Maven: java -version y mvn -version.
- PostgreSQL 18 y psql; una instancia local con una base **vacía y desechable** llamada facturador_test. El usuario de práctica debe poder crear las tablas y la extensión btree_gist.
- Node.js 24 y npm; Python 3 para las pruebas HTTP. Chromium de Playwright solo para pruebas de navegador.
- Para el primer arranque se requiere acceso a repositorios de dependencias. Después es posible estudiar todas las referencias sin red; ejecutar sin red exige haber preparado Maven, npm y el navegador.

## 2. Base de datos

Abre PowerShell en la copia de facturador-ecuador. Si psql está en PATH, ejecuta los siete SQL en orden. Introduce la contraseña de tu usuario local cuando psql la solicite.

```powershell
$archivos = @('01_schema.sql','02_seed.sql','03_consultas.sql',
    '04_pruebas.sql','05_version_borrador.sql','06_simulador.sql',
    '07_nota_credito_local.sql')
foreach ($archivo in $archivos) {
    psql -h 127.0.0.1 -U demo -d facturador_test -v ON_ERROR_STOP=1 -f "01-postgresql/$archivo"
    if ($LASTEXITCODE -ne 0) { throw "Error en $archivo" }
}
```

No vuelvas a aplicar el esquema sobre una base existente. Las consultas y pruebas iniciales son parte del recorrido didáctico; 04_pruebas.sql revierte sus datos.

## 3. Backend

En otra PowerShell, desde la raíz de la copia, ajusta la conexión y define dos contraseñas ficticias de al menos 12 caracteres y máximo 72 bytes UTF-8. No guardes claves reales en el proyecto.

```powershell
$env:FACTURADOR_DB_URL = 'jdbc:postgresql://127.0.0.1:5432/facturador_test'
$env:FACTURADOR_DB_USER = 'demo'
$env:FACTURADOR_DB_PASSWORD = Read-Host 'Clave PostgreSQL de practica' -MaskInput
$env:FACTURADOR_ADMIN_PASSWORD = Read-Host 'Clave admin-demo de practica' -MaskInput
$env:FACTURADOR_OPERADOR_PASSWORD = Read-Host 'Clave operador-demo de practica' -MaskInput
Set-Location 02-spring-boot
mvn spring-boot:run
```

PowerShell 7 admite MaskInput. La creación de usuarios no cambia hashes ya existentes. El servidor solo escucha en 127.0.0.1:8080.

## 4. Angular

En otra terminal, desde la copia del proyecto:

```powershell
Set-Location 03-angular
npm ci --no-audit --no-fund
npm start
```

Abre http://localhost:4200. Inicia con admin-demo o operador-demo y la clave que configuraste. El proxy Angular apunta al backend local.

## 5. Recorrido manual

1. Inicia como administrador; comprueba emisor ficticio y tarifas de simulación.
2. Registra un cliente ficticio y selecciona un producto existente.
3. Guarda una factura, revisa importes, confirma y abre el historial.
4. En el laboratorio elige respuesta perdida. Procesa una vez y luego recupera el resultado.
5. Registra un cobro parcial y comprueba el saldo. Descarga el PDF y XML de práctica.
6. Emite otra factura, autorízala en simulación y corrígela totalmente **sin pagos**.
7. Cierra sesión y vuelve como facturador. Comprueba que no puede administrar catálogos ni configuración.
8. Compara capturas/README.md dentro de 03-angular.

## 6. Pruebas

Las pruebas unitarias Maven y Angular se pueden ejecutar independientemente:

```powershell
mvn -f 02-spring-boot/pom.xml test
Set-Location 03-angular
npm test
```

La batería integral no es un conjunto de scripts aislados: comparte datos y secuenciales en una base vacía. Consulta 06-pruebas/README.md antes de ejecutarla. Nunca la ejecutes sobre una base con facturas que quieras conservar.

## 7. Laboratorio normativo

Las muestras XML, firmas y solicitudes SOAP conservadas están en 04-normativa-sri/evidencias. Para repetir la validación contra XSD originales se necesita adquirir los paquetes públicos y XMLDSig una vez; consulta su BUILD_ORDER.md. No se distribuyen certificados privados ni esquemas de terceros. No se efectúa una conexión al SRI, ni siquiera de certificación.
