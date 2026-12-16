# language: es
# Fecha de referencia de las pruebas: 2026-06-15
Característica: Derivación de pacientes a especialistas
  Como médico por especialidad
  Quiero derivar a los pacientes a otros especialistas cuando su condición lo amerite
  Para asegurar una atención especializada oportuna.

  Antecedentes:
    Dado que el paciente "12345678" fue admitido en el servicio médico de DBUN-Salud

  Escenario: Derivar a un paciente admitido a una especialidad diferente
    Cuando el médico "Dra. Salazar" de la especialidad "MEDICINA_GENERAL" deriva al paciente "12345678" a la especialidad "CARDIOLOGIA" con prioridad "URGENTE" y motivo "Dolor torácico persistente"
    Entonces la derivación se registra sin errores
    Y el paciente "12345678" debe tener una derivación registrada
    Y la última derivación debe estar en estado "PENDIENTE" con especialidad destino "CARDIOLOGIA" y prioridad "URGENTE"
    Y la derivación debe indicar al médico "Dra. Salazar" y motivo "Dolor torácico persistente"

  Escenario: Derivar a un paciente a una especialidad con prioridad normal
    Cuando el médico "Dr. Ruiz" de la especialidad "MEDICINA_GENERAL" deriva al paciente "12345678" a la especialidad "DERMATOLOGIA" con prioridad "NORMAL" y motivo "Lesión cutánea"
    Entonces la derivación se registra sin errores
    Y la última derivación debe estar en estado "PENDIENTE" con especialidad destino "DERMATOLOGIA" y prioridad "NORMAL"

  Escenario: Rechazar la derivación de un paciente no admitido
    Cuando intento que el médico "Dra. Salazar" de la especialidad "MEDICINA_GENERAL" derive al paciente "87654321" a la especialidad "CARDIOLOGIA" con prioridad "URGENTE" y motivo "Dolor torácico"
    Entonces se rechaza la derivación con el error "no está admitido"
    Y el paciente "87654321" no debe tener derivaciones registradas

  Escenario: Rechazar la derivación a la misma especialidad
    Cuando intento que el médico "Dra. Salazar" de la especialidad "MEDICINA_GENERAL" derive al paciente "12345678" a la especialidad "MEDICINA_GENERAL" con prioridad "NORMAL" y motivo "Control"
    Entonces se rechaza la derivación con el error "debe ser diferente a la especialidad de origen"
    Y el paciente "12345678" no debe tener derivaciones registradas

  Escenario: Rechazar la derivación sin motivo
    Cuando intento que el médico "Dra. Salazar" de la especialidad "MEDICINA_GENERAL" derive al paciente "12345678" a la especialidad "OFTALMOLOGIA" con prioridad "NORMAL" y motivo ""
    Entonces se rechaza la derivación con el error "motivo de la derivación es obligatorio"
    Y el paciente "12345678" no debe tener derivaciones registradas
