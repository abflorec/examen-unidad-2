# Actores y casos de uso — DBUN-Salud

## 1. Contexto

DBUN-Salud es el sistema integral de salud y kardex para farmacia de la Dirección de Bienestar Universitario. Atiende a la comunidad universitaria en tres procesos clave: admisión al servicio médico, derivación a especialistas y control de existencias de farmacia con señales de vencimiento.

## 2. Actores

| Actor | Descripción | Necesidad principal |
|---|---|---|
| Paciente universitario | Estudiante, docente o administrativo que solicita atención médica. | Ser admitido y recibir atención oportuna y derivación especializada. |
| Enfermero de admisión | Personal que registra el ingreso al servicio médico. | Validar identidad y código universitario, evitar duplicidad de admisiones activas. |
| Médico por especialidad | Profesional que atiende y deriva pacientes. | Derivar a otra especialidad con prioridad y motivo clínico. |
| Personal de farmacia | Responsable del kardex y abastecimiento de medicamentos. | Conocer lotes próximos a vencer y recibir sugerencias de reabastecimiento. |
| Administrador del sistema | Gestiona catálogos, stock mínimo y parámetros de alerta. | Configurar reglas y supervisar la operación. |

## 3. Casos de uso

| Código | Caso de uso | Actores | Historia relacionada |
|---|---|---|---|
| CU-01 | Registrar admisión al servicio médico | Enfermero de admisión, paciente universitario | HU-001 |
| CU-02 | Consultar admisión activa | Enfermero de admisión, médico | HU-001, HU-002 |
| CU-03 | Derivar paciente a especialista | Médico por especialidad | HU-002 |
| CU-04 | Consultar derivaciones por paciente | Médico, enfermero | HU-002 |
| CU-05 | Registrar entrada y salida de medicamentos | Personal de farmacia | HU-003 |
| CU-06 | Consultar señales de vencimiento | Personal de farmacia | HU-003 |
| CU-07 | Consultar sugerencias de reabastecimiento | Personal de farmacia, administrador | HU-003 |

## 4. Reglas transversales

- Toda persona admitida debe pertenecer a la comunidad universitaria y contar con código universitario.
- La derivación solo procede si existe una admisión activa del paciente.
- Las salidas de farmacia se realizan por FEFO (First Expired, First Out) y no pueden exceder el stock disponible.
- Las fechas de referencia permiten pruebas reproducibles sin depender del reloj del sistema.
