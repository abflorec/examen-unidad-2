# language: es
# Fecha de referencia de las pruebas: 2026-06-15
Característica: Admisión al servicio médico de DBUN-Salud
  Como enfermero de admisión
  Quiero admitir a cualquier persona de la universidad al servicio médico
  Para que estudiantes, docentes y administrativos accedan a la atención de salud.

  Escenario: Admitir a un estudiante de la universidad
    Cuando registro la admisión del paciente "Ana Torres" con DNI "12345678", código universitario "20241234", tipo de miembro "ESTUDIANTE", atendido por el enfermero "Enf. López" y motivo "Dolor de cabeza"
    Entonces la admisión se registra sin errores
    Y el paciente "12345678" debe estar admitido en el servicio médico
    Y la admisión debe tener estado "ADMITIDO" y enfermero "Enf. López"

  Escenario: Admitir a un docente de la universidad
    Cuando registro la admisión del paciente "Carlos Ruiz" con DNI "23456789", código universitario "DOC-001", tipo de miembro "DOCENTE", atendido por el enfermero "Enf. López" y motivo "Control de presión"
    Entonces la admisión se registra sin errores
    Y el paciente "23456789" debe estar admitido en el servicio médico
    Y la admisión debe tener tipo de miembro "DOCENTE"

  Escenario: Rechazar la admisión de una persona sin código universitario
    Cuando intento registrar la admisión del paciente "Luis Paredes" con DNI "45678912", código universitario "", tipo de miembro "ESTUDIANTE", atendido por el enfermero "Enf. López" y motivo "Consulta general"
    Entonces se rechaza la admisión con el error "código universitario es obligatorio"
    Y el paciente "45678912" no debe estar admitido en el servicio médico

  Escenario: Rechazar la admisión con DNI inválido
    Cuando intento registrar la admisión del paciente "Marta Díaz" con DNI "1234", código universitario "20245678", tipo de miembro "ADMINISTRATIVO", atendido por el enfermero "Enf. López" y motivo "Control"
    Entonces se rechaza la admisión con el error "DNI inválido"
    Y el paciente "1234" no debe estar admitido en el servicio médico

  Escenario: Rechazar una segunda admisión activa del mismo paciente
    Dado que el paciente "12345678" fue admitido con código universitario "20241234" y tipo de miembro "ESTUDIANTE"
    Cuando intento registrar la admisión del paciente "Ana Torres" con DNI "12345678", código universitario "20241234", tipo de miembro "ESTUDIANTE", atendido por el enfermero "Enf. López" y motivo "Nueva consulta"
    Entonces se rechaza la admisión con el error "ya tiene una admisión activa"
    Y el paciente "12345678" debe estar admitido en el servicio médico
