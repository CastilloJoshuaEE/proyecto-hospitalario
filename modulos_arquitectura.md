# Módulos del programa

El código se organiza en tres paquetes principales, reflejando una clara separación de responsabilidades:


| Paquete                | Descripción                                                                                                                                                                                                          | Clases Principales                                                                                                                 |
| ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| **`clases`**   | **Modelo de datos.** Contiene la definición de todas las entidades del negocio (Médico, Paciente, Consulta, etc.). Son las clases que representan los objetos del mundo real que el programa maneja.          | `Persona`, `Medico`, `Paciente`, `Consulta`, `Direccion`, `Telefono`, `Especialidades` (enum), `Operadora` (enum). |
| **`Recursos`** | **Gestión de datos y persistencia.** Encargado de almacenar las listas de objetos (`ListasObjetos`) y de guardar/cargar esos datos del disco duro (`Serializacion`). Actúa como el "repositorio" central. | `ListasObjetos`, `Serializacion`.                                                                                              |
| **`gui`**      | **Interfaz de usuario y control.** Agrupa todas las clases que construyen la interfaz gráfica (ventanas, formularios, tablas) y que contienen la lógica para responder a las acciones del usuario.            | `FrmSistema`, `FrmSistemaListener`, `IFrmMedico`, `IFrmPaciente`, `IFrmConsulta`, `IFrmBuscadorIdHistorial`, etc.      |



## Arquitectura y patrón de Diseño

El sistema implementa una arquitectura que se asemeja fuertemente al patrón  **MVC**  sin serlo del todo.

* **Modelo (El "Modelo"):** Representado por las clases del paquete `clases` (como `Medico`, `Paciente`, `Consulta`). Estas clases encapsulan los datos y la lógica de negocio fundamental (ej. cómo se genera un carnet o un ID de historial). `ListasObjetos` actúa como un contenedor o "Agregado" del modelo.
* **Vista (La "Vista"):** Compuesta por todas las clases de interfaz gráfica que extienden de `JInternalFrame` o `JFrame` (ej. `IFrmMedico`, `IFrmListaPacientes`, `FrmSistema`). Su única responsabilidad es presentar la información y los controles al usuario.
* **Controlador (El "Controlador"):** Este rol lo ejerce principalmente la clase `FrmSistemaListener`, que implementa `ActionListener`. Su función es escuchar los eventos de la vista (clics en botones, menús) y ejecutar la lógica de respuesta correspondiente, como abrir otra ventana o llamar a funciones del modelo.

Además del MVC, se identifican otros patrones y conceptos:

* **Patrón Singleton (Implícito):** La instancia de `ListasObjetos` (el modelo principal) se crea una sola vez en `FrmPrincipal` y se pasa como referencia a todas las ventanas (vistas) que la necesitan. Aunque no es una implementación clásica, este mecanismo asegura que toda la aplicación trabaje sobre un único conjunto de datos en memoria.
* **Patrón de Fachada (Facade):** `ListasObjetos` actúa como una fachada para las operaciones sobre las listas de médicos, pacientes y consultas, ofreciendo métodos simples como `agregarMedico()`, `obtenerPacientePorCedula()`, etc., que ocultan la complejidad de las búsquedas internas en los `ArrayList`.
* **Herencia:** Se usa extensivamente. `Medico` y `Paciente` heredan de la clase abstracta `Persona`. En la GUI, `IFrmMedico` e `IFrmPaciente` heredan de `IFrmPersona`. Esto promueve la reutilización de código.
* **Composición:** Las clases `Medico` y `Paciente` "tienen un" (`has-a`) `List<Telefono>` y `List<Direccion>`. Una `Consulta` "tiene un" `Medico` y "tiene un" `Paciente`.
* **Programación Orientada a Eventos:** Toda la interacción en la GUI está basada en eventos (ActionEvents) y sus listeners, que es el estándar en Swing.
