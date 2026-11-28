<div align="center">

<img src="docs/media/00-portada-codetrace.jpg" alt="CodeTrace: símbolo de reconstrucción de código y logotipo oficial" width="100%">

# CodeTrace

### Aprende código reconstruyéndolo. Explora proyectos sin alterar sus originales.

**Un espacio de práctica de mecanografía para código real, con explorador, lectura, progreso y mapa de dependencias.**

Java 21 · JavaFX · Windows 11 · 14 lenguajes en la biblioteca de práctica · [Licencia MIT](LICENSE)

[Qué puedes hacer](#qué-puedes-hacer) · [Capturas](#capturas-de-pantalla) · [Instalación](#instalación-y-primeros-pasos) · [Desarrollo](#desarrollo) · [Estado del proyecto](#estado-del-proyecto)

</div>

![CodeTrace mostrando una clase Java de práctica y el explorador virtual](docs/media/01-biblioteca-java.jpg)

> **Lee el código. Reconstruye su estructura. Escríbelo con precisión.** CodeTrace no pretende sustituir tu editor o tu IDE. Está pensado para estudiar la organización de programas y practicar su escritura, sin modificar los archivos que sirven de referencia.

## Qué puedes hacer

- **Personalizar lo que practicas.** Activa o desactiva «Practicar comentarios» para concentrarte en el código de los lenguajes admitidos; los comentarios permanecen visibles. El progreso se recalcula sin eliminar lo ya mecanografiado.
- **Practicar sobre una plantilla real.** Los caracteres de referencia permanecen visibles mientras escribes: los aciertos, errores y caracteres pendientes tienen estados diferenciados. Puedes seleccionar líneas, ajustar el tamaño de letra y usar un modo de concentración.
- **Reconstruir un proyecto de manera virtual.** Reproduce su estructura de carpetas y archivos, manualmente o mediante reglas automáticas, sin escribir encima de la referencia original.
- **Seguir el progreso.** Consulta el avance por archivo y proyecto; filtra carpetas y categorías, registra aciertos y velocidad, y guarda sesiones `.ctrace` para retomarlas más adelante.
- **Explorar proyectos existentes.** Navega el árbol de archivos, busca contenido y consulta código o archivos de configuración de solo lectura. La navegación está optimizada para proyectos grandes.
- **Explorar la dimensión del código.** El mapa representa carpetas y dependencias explícitas detectadas. Desde su menú contextual puedes **mostrar u ocultar archivos de código** como nodos secundarios, conectados a la carpeta que los contiene. La raíz se identifica en rojo; la búsqueda por nombre resalta coincidencias en naranja y el clic selecciona en morado. Doble clic abre el archivo salvo en navegación segura; no se realizan análisis semánticos nuevos. El dibujo está limitado para proteger el rendimiento y señala las vistas parciales. [Comportamiento del mapa](docs/MAPA-ESTRUCTURA-DEPENDENCIAS.md).
- **Estudiar recursos complementarios.** Abre README con Markdown renderizado e imágenes locales; consulta imágenes, audio y vídeo compatibles, y utiliza una consola para ejecutar **comandos explícitos** sobre el proyecto real.

## Identidad de CodeTrace

El símbolo de la aplicación utiliza ventanas de código superpuestas y una barra
de progreso; es un PNG transparente integrado en la aplicación y el instalador.
Las sesiones `.ctrace` tienen un **icono de documento independiente**, con
indicadores pastel de práctica correcta e incorrecta. Ambos se convierten a
ICO multirresolución durante el empaquetado Windows. El autor y editor del
programa es **Marcos Moreira**, también identificado en sus metadatos.
[Guía de identidad visual](docs/IDENTIDAD-VISUAL.md).

## Capturas de pantalla

### Aprende con una biblioteca organizada

![Biblioteca Java con fundamentos, estructuras de datos, algoritmos y patrones](docs/media/01-biblioteca-java.jpg)

La biblioteca offline reúne fundamentos, estructuras de datos, algoritmos, patrones y arquitecturas de software en 14 lenguajes. El catálogo candidato v40 contiene 3.203 archivos de referencia (no 3.203 programas independientes), incluyendo Java 21, C# 14/.NET 10, Python, C, C++ y TypeScript. Los fragmentos originales de TypeScript se conservan con su atribución y no todos son programas autónomos.

[Guía de la biblioteca](docs/BIBLIOTECA-PRACTICA.md) · [Patrones de Counter-Strike](docs/COUNTER-STRIKE-PATRONES-JAVA.md).

### Consulta documentación directamente dentro del proyecto

![README Markdown renderizado dentro de CodeTrace](docs/media/02-markdown.jpg)

### Descubre cómo se relacionan los archivos

![Mapa de dependencias de un proyecto Java con nodos y conexiones](docs/media/03-mapa-dependencias.jpg)

### Practica de forma visual y revisa tus errores

![Práctica de transcripción con indicadores verdes y rojos](docs/media/04-practica-tipografia.jpg)

### Ejecuta comandos de forma consciente

![Consola integrada mostrando el comando dir sobre una carpeta de referencia](docs/media/05-consola.jpg)

**Nota de seguridad:** la consola trabaja sobre los archivos **reales de la carpeta de referencia**, no sobre el espacio virtual. Ejecuta únicamente comandos que conozcas, preferiblemente en una copia de prueba.

## Instalación y primeros pasos

**Plataforma principal:** Windows 11.

**Descargas oficiales:** [CodeTrace v0.3.5 — Windows](https://github.com/marcos-moreira-dev/CodeTrace/releases/tag/v0.3.5).

- **Instalador `.exe`:** instalación normal y asociación de sesiones `.ctrace`.
- **Archivo `.zip` portable:** descomprime y ejecuta `CodeTrace.exe` sin instalar Java por separado.
- **SHA-256:** se publica junto a ambos archivos para verificar sus descargas.

La versión publicada sigue siendo v0.3.5 hasta que se apruebe y publique el siguiente instalador. El instalador no tiene firma digital; Windows puede mostrar advertencias de SmartScreen.

Para probar el código fuente necesitas **Eclipse Temurin JDK 21**, **Maven** y un entorno gráfico de Windows:

```powershell
git clone https://github.com/marcos-moreira-dev/CodeTrace.git
cd CodeTrace
.\scripts\diagnostico.bat
```

El diagnóstico ejecuta las pruebas, abre la interfaz y produce un paquete de retroalimentación. Los scripts de compilación y empaquetado están documentados en [scripts/README.md](scripts/README.md).

## Desarrollo

**Stack:** Java 21, JavaFX 21, Maven, JUnit 5 y `jpackage` para Windows. El proyecto distingue los archivos fuente de referencia del estado de reconstrucción virtual y conserva sesiones de trabajo en archivos propios.

- [Guía de arquitectura y Javadoc](docs/GUIA-DE-ARQUITECTURA-CODETRACE.md)
- [Contrato de producto](docs/PRODUCTO.md)
- [Versiones y comandos de la biblioteca](docs/LENGUAJES-Y-COMANDOS.md)
- [Pruebas de aceptación Windows](docs/QA-WINDOWS.md)

Para compilar y verificar, en el entorno configurado:

```powershell
mvn -B verify
```

Para generar un ZIP portable, y opcionalmente el instalador con las herramientas necesarias:

```powershell
.\scripts\package-windows.ps1 -Installer
```

**FFmpeg no se redistribuye por defecto.** Cuando está instalado y CodeTrace lo detecta, puede facilitar la vista previa local de formatos que JavaFX no soporta directamente; sus avisos y condiciones de redistribución deben verificarse antes de incluirlo en un instalador.

## Estado del proyecto

**Versión pública:** v0.3.5. **Catálogo del código fuente candidato:** v40, sujeto a pruebas automatizadas y aceptación Windows. Consulta las [versiones publicadas](https://github.com/marcos-moreira-dev/CodeTrace/releases) para obtener el instalador oficial.

**Código fuente original:** licencia [MIT](LICENSE), © 2026 Marcos Moreira. Puedes usarlo, modificarlo y distribuirlo, incluso comercialmente, conservando el aviso y la licencia; no debes mostrar ningún contacto personal. Los elementos gráficos originales y los componentes de terceros tienen alcances distintos: [identidad y recursos](LICENSING.md) y [avisos de terceros](THIRD-PARTY-NOTICES.md). El nombre CodeTrace no se declara marca registrada.

---

<div align="center">

**CodeTrace** — una forma más deliberada de aprender cómo se construye el software.

Desarrollado por Marcos Moreira.

</div>

