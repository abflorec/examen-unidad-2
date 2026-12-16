# Épicas del producto — DBUN-Salud

## EP-01 — Admisión al servicio médico

**Objetivo:** registrar el ingreso de estudiantes, docentes y administrativos al servicio médico de DBUN-Salud con identificación válida y control de admisiones activas.

**Historias:** HU-001.

**Criterio de éxito:** el enfermero de admisión registra al paciente en una sola operación y el sistema rechaza datos inválidos o admisiones duplicadas.

## EP-02 — Derivación a especialistas

**Objetivo:** permitir que los médicos deriven pacientes admitidos hacia otra especialidad, priorizando los casos urgentes y dejando evidencia del motivo clínico.

**Historias:** HU-002.

**Criterio de éxito:** toda derivación queda en estado PENDIENTE, con especialidad de destino distinta a la de origen y prioridad NORMAL o URGENTE.

## EP-03 — Kardex y abastecimiento de farmacia

**Objetivo:** llevar el control de lotes y movimientos, emitir señales de vencimiento por nivel de riesgo y sugerir reabastecimiento por vencimiento próximo o stock bajo mínimo.

**Historias:** HU-003.

**Criterio de éxito:** las salidas descuentan primero los lotes más próximos a vencer y el kardex alerta oportunamente sobre riesgos de pérdida o desabastecimiento.

## EP-04 — Reportes y seguridad

**Objetivo:** consolidar información para la toma de decisiones y asegurar el acceso por roles.

**Historias candidatas:** reporte de atenciones por especialidad, trazabilidad de movimientos y control de acceso (no priorizadas en el examen).
