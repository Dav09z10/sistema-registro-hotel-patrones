# 🏨 Sistema de registro hotelero

Aplicación de consola en Java que modela el registro de huéspedes mediante los procesos de **check-in** y **check-out**. El proyecto demuestra cómo integrar validaciones de estado con automatizaciones para los dispositivos de una habitación, aplicando los patrones **Observer**, **Command** y una fábrica sencilla.

> Proyecto académico enfocado en diseño orientado a objetos: muestra cómo separar la validación del flujo hotelero de las acciones que se ejecutan en cada habitación.

## ✨ ¿Qué hace?

- Administra habitaciones en memoria; al iniciar, crea las habitaciones 101 a 105.
- Valida que una habitación exista y esté disponible antes de aceptar un check-in.
- Valida que esté ocupada antes de procesar un check-out.
- Ante cada operación válida, automatiza teléfono, termostato, sistema eléctrico y reloj.
- Informa por consola cuando una operación no es válida, por ejemplo, intentar registrar de nuevo una habitación ocupada.

La validación de este ejemplo corresponde al **estado de la habitación y a las transiciones de check-in/check-out**. No incluye persistencia, interfaz gráfica, autenticación ni validación de datos personales.

## 🧭 Flujo de ejecución

```text
Recepcion
   │ solicita check-in/check-out
   ▼
SistemaHotelero ── busca la habitación y valida su estado
   │ operación permitida
   ▼
Habitacion ── actualiza su estado y publica el evento
   ▼
GestorConfiguracionAutomatica (Observer)
   │ selecciona los comandos según el evento
   ▼
Comandos (Command) ── ejecutan acciones en los dispositivos
```

1. `Recepcion` configura el sistema y crea las habitaciones 101–105.
2. `SistemaHotelero` busca la habitación y verifica la transición permitida: `DISPONIBLE → OCUPADA` para check-in o `OCUPADA → DISPONIBLE` para check-out.
3. Si la habitación no existe o su estado no permite la operación, el sistema muestra un error y no cambia su estado.
4. Si la operación es válida, `Habitacion` cambia el estado y notifica el evento correspondiente.
5. El gestor recibe la notificación y ejecuta la lista de comandos configurada para check-in o check-out.

## 🧩 Arquitectura y patrones de diseño

El código está organizado en paquetes por responsabilidad, sin depender de un framework:

| Paquete | Responsabilidad |
| --- | --- |
| `sistemafabrica` | Inicialización, coordinación del sistema, estados y creación de configuraciones. |
| `observerpattern` | Modelo de habitación, notificación de eventos y automatización observadora. |
| `comandopattern` | Interfaz de comando y acciones concretas para los dispositivos. |
| `dispositivos` | Componentes que representan el teléfono, termostato, electricidad y reloj. |

### Observer — notificar cambios de estado

`Habitacion` actúa como sujeto: al completar un check-in o check-out notifica a los objetos `IObservador`. `GestorConfiguracionAutomatica` implementa esa interfaz y reacciona al evento. Así, la habitación no necesita conocer los detalles de cada acción de automatización.

**Cómo extenderlo:** implementar `IObservador` para añadir otro componente que responda a los eventos y registrarlo con `Habitacion.agregarObservador(...)`.

### Command — encapsular acciones

`IComando` define `ejecutar(Habitacion)`. Cada clase concreta encapsula una acción, como activar el teléfono, configurar el termostato o apagar la electricidad. El gestor ejecuta listas de comandos diferentes para check-in y check-out.

**Cómo extenderlo:** crear una clase que implemente `IComando` y agregar una instancia a la lista correspondiente en `FabricaConfiguracionHotelera`.

### Fábrica sencilla — centralizar la creación

`FabricaConfiguracionHotelera` crea habitaciones y construye el gestor junto con sus listas de comandos. Esto concentra la configuración inicial en un solo lugar y evita dispersar la composición de automatizaciones por el flujo de recepción.

**Cómo extenderla:** actualizar los métodos de creación de comandos para ajustar la secuencia de acciones, o ampliar la fábrica si se necesitan distintas configuraciones de habitación.

## ✅ Validación del flujo

La validación se realiza en `SistemaHotelero` antes de invocar los métodos de `Habitacion`:

- **Check-in:** la habitación debe existir y tener estado `DISPONIBLE`.
- **Check-out:** la habitación debe existir y tener estado `OCUPADA`.
- **Operación no permitida:** se informa el error y no se notifica ningún evento.

Esto evita, por ejemplo, que un segundo check-in sobre una habitación ya ocupada ejecute otra vez los comandos de llegada. El estado se actualiza al procesar una transición válida y luego se notifica a los observadores.

## 🛠️ Tecnologías

- **Java 22** (configurado en `nbproject/project.properties` como nivel de compilación y destino).
- **Apache Ant** para compilar y ejecutar mediante `build.xml`.
- Proyecto compatible con **NetBeans**.
- Sin dependencias externas declaradas.

## ▶️ Ejecutar el proyecto

Se requiere un JDK 22 o superior y Apache Ant instalado.

```bash
git clone https://github.com/Dav09z10/sistema-registro-hotel-patrones.git
cd sistema-registro-hotel-patrones
ant clean jar
ant run
```

También se puede abrir el proyecto en NetBeans y ejecutar la clase principal `sistemafabrica.Recepcion`. El método `main` muestra ejemplos de check-in válido, intento repetido y check-out.

## 📁 Estructura

```text
src/
├── comandopattern/   # Interfaz y comandos concretos
├── dispositivos/    # Dispositivos simulados de la habitación
├── observerpattern/  # Habitación, observador y automatización
└── sistemafabrica/   # Recepción, coordinación, estados y fábrica
```

## 🎯 Alcance y posibles mejoras

Este proyecto se centra en practicar patrones de diseño y validación de transiciones de estado en un flujo hotelero pequeño. Como siguientes pasos podrían añadirse persistencia, pruebas automatizadas, una interfaz para recepción, validación de entradas desde el usuario y una capa de servicios para separar aún más las reglas de negocio.
