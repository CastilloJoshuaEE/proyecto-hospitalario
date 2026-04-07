## Flujo entre ventanas de la GUI

El flujo se controla centralizadamente en `FrmSistemaListener`.

1. La ventana principal `FrmSistema` contiene un `JDesktopPane` y una barra de menú. Cada opción del menú tiene asociado un `ActionListener` (que es el propio `FrmSistemaListener`).
2. Cuando el usuario hace clic en una opción de menú, el método `actionPerformed` del listener identifica el origen del evento (ej. `if (obj == frm.getMniNuevoMedico())`).
3. Dependiendo de la opción, se crea una nueva instancia de una ventana interna (`JInternalFrame`), como `IFrmMedico`, `IFrmListaPacientes`, etc.
4. La nueva ventana se agrega al `JDesktopPane` de la ventana principal (`frm.getDesktop().add(iframe)`) y se hace visible.
5. Cada ventana interna (vista) gestiona su propio ciclo de vida. Puede abrir otras ventanas a su vez, por ejemplo, `IFrmBuscadorCedulaMedico` puede crear `IFrmEditarMedico`. En estos casos, la ventana padre suele pasar una referencia al objeto (`Medico`, `Paciente`) que se va a editar.
6. Al cerrar una ventana interna (con el botón "X"), se ejecuta `dispose()`, eliminándola del escritorio pero sin afectar al resto de la aplicación.
