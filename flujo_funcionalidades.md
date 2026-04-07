# Flujo de trabajo de las funcionalidades principales

## Flujo de registro de un paciente

1. El usuario hace clic en el menú `Nuevo > Paciente`.
2. El listener (`FrmSistemaListener`) captura el evento y crea una nueva instancia de `IFrmPaciente`.
3. Se abre una ventana interna con el formulario para el médico.
4. El usuario completa los datos (nombre, apellidos, cédula, teléfono, direcciones).
5. Al hacer clic en "Guardar", se ejecutan las validaciones:

   * Verificar que los campos obligatorios no estén vacíos.
   * Validar que el número de teléfono y la cédula tengan 10 dígitos.
   * **Validación clave:** Verificar que la cédula no exista ya en la lista de pacientes.
6. Si todas las validaciones son exitosas, se crea un objeto `Paciente`, y se agrega a la lista central `lstPaciente` dentro de `ListasObjetos`.
7. El sistema guarda automáticamente la lista completa en el archivo `./src/ArchivoConsulta.pooyeii` mediante la clase `Serializacion`.

## Flujo de registro de un médico

1. El usuario hace clic en el menú `Nuevo > Médico`.
2. El listener (`FrmSistemaListener`) captura el evento y crea una nueva instancia de `IFrmMedico`.
3. Se abre una ventana interna con el formulario para el médico.
4. El usuario completa los datos (nombre, apellidos, cédula, teléfono, dos direcciones, especialidad).
5. Al hacer clic en "Guardar", se ejecutan las validaciones:
   * Verificar que los campos obligatorios no estén vacíos.
   * Validar que el número de teléfono y la cédula tengan 10 dígitos.
   * **Validación clave:** Verificar que la cédula no exista ya en la lista de médicos.
6. Si todas las validaciones son exitosas, se crea un objeto `Medico`, se genera su `carnet` automáticamente y se agrega a la lista central `lstMedico` dentro de `ListasObjetos`.
7. El sistema guarda automáticamente la lista completa en el archivo `./src/ArchivoConsulta.pooyeii` mediante la clase `Serializacion`.

## Flujo de registro de una consulta

1. El usuario hace clic en el menú `Nuevo > Consulta`.
2. El listener (`FrmSistemaListener`) crea una nueva instancia de `IFrmConsulta`.
3. Se abre la ventana de consulta. El usuario ingresa la fecha (día, mes, año), la hora (horas, minutos), las cédulas del paciente y del médico, el consultorio, el diagnóstico y la receta.
4. Al guardar, el sistema:
   * Valida que los campos numéricos (fecha/hora) sean correctos.
   * Valida el formato de las cédulas.
   * Busca el `Medico` y el `Paciente` en las listas centrales usando las cédulas proporcionadas.
5. Si el médico o el paciente no existen, se muestra un mensaje de error y la operación se cancela.
6. Si existen, se crea un nuevo objeto `Consulta`. Este objeto recibe automáticamente un `id` único autoincremental.
7. La consulta se agrega a `lstConsulta` en `ListasObjetos`.
8. Los datos se serializan y se guardan en el archivo.

## Flujo de búsqueda por ID de historial clínico

1. El usuario selecciona el menú `Buscadores > Por ID de Historial Clínico`.
2. El listener crea una instancia de `IFrmBuscadorIdHistorial`, pasándole las listas de pacientes y consultas.
3. El usuario introduce un ID de historial en la ventana y hace clic en "Buscar".
4. El programa recorre la lista de pacientes buscando una coincidencia con `paciente.getIdHistorial()`.
5. **Si se encuentra el paciente:**
   * Muestra sus datos personales (nombre, cédula, etc.).
   * Filtra la lista global de `consultas` para encontrar todas aquellas donde `consulta.getPaciente().getIdHistorial()` coincida con el ID buscado.
   * Muestra una lista detallada de todas las consultas encontradas.
6. **Si NO se encuentra el paciente:**
   * Muestra un mensaje de "No encontrado".
   * Se habilita un botón para "Agregar Paciente", que abre el formulario de registro de pacientes.
