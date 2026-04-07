# Sistema de gestión de consultas Médicas

## ¿Qué hace el programa?

El programa es un sistema de gestión de consultas médicas con interfaz gráfica de usuario (GUI). Su propósito principal es permitir la administración digital de los datos fundamentales de una clínica o consultorio médico.

Las funcionalidades clave son:

* **Gestión de Médicos:** Registrar, editar, listar y buscar médicos. Cada médico tiene atributos como especialidad (oftalmólogo, cardiólogo, etc.), un carnet generado automáticamente, datos personales (nombre, cédula), teléfonos y direcciones.
* **Gestión de Pacientes:** Registrar, editar, listar y buscar pacientes. A cada paciente se le asigna un ID de historial clínico único y se almacenan sus datos personales, teléfonos y direcciones.
* **Gestión de Consultas Médicas:** Registrar nuevas consultas, asociándolas a un médico y a un paciente, con fecha, hora, diagnóstico, receta y consultorio. El sistema muestra un listado de todas las consultas.
* **Búsqueda Avanzada:** Incluye un buscador especial para localizar a un paciente por su ID de historial clínico y mostrar un resumen completo de sus datos y todas sus consultas asociadas.
* **Persistencia de Datos:** Toda la información ingresada (médicos, pacientes, consultas) se guarda automáticamente en un archivo binario y se carga al iniciar el programa, gracias a un sistema de serialización de objetos.

## Objetivos

1. **Digitalizar y centralizar** la información de médicos, pacientes y consultas en un solo lugar, eliminando la necesidad de registros en papel.
2. **Optimizar los flujos de trabajo** al agilizar procesos como el registro de pacientes, la asignación de consultas y la búsqueda de historiales clínicos.
3. **Mejorar la integridad de los datos** mediante validaciones (ej. formato de cédula, unicidad de cédulas, rangos de fecha) y evitando duplicidades.
4. **Asegurar la persistencia de la información** para que los datos no se pierdan al cerrar la aplicación, implementando un sistema de guardado y carga automática.
5. **Proveer una interfaz gráfica intuitiva** basada en ventanas internas (`JInternalFrame`) dentro de un escritorio principal (`JDesktopPane`), similar a múltiples aplicaciones abiertas simultáneamente.

VIDEO DEMOSTRATIVO

https://drive.google.com/file/d/1BByHSAnPwCAOPpEk5yBINgvToNvgR2ig/view?usp=sharing
