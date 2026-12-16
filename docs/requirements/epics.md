# Épicas del proyecto

El proyecto **FarmaSalud - Sistema Integral de Salud y Kardex para Farmacia** se organiza en cuatro épicas. La entrega evalúa las tres historias más relevantes, una por cada épica principal.

## EP-01: Gestión de inventario y kardex de medicamentos

**Objetivo:** mantener un control confiable del inventario por lote, con saldos actualizados, trazabilidad de movimientos y alertas que eviten pérdidas por vencimiento y quiebres de stock.

**Actores:** Químico Farmacéutico, Administrador.

**Historias:**
- **HU-001 (seleccionada):** Registrar entradas y salidas de medicamentos por lote con saldo actualizado y alertas de vencimiento y stock mínimo.
- HU-004: Consultar el kardex histórico por medicamento y rango de fechas.
- HU-005: Registrar bajas por vencimiento o merma con sustento.

**Criterios de éxito:** el stock total coincide con la suma de lotes; las salidas descuentan primero el lote más próximo a vencer (FEFO); las alertas se generan de forma automática.

## EP-02: Dispensación de recetas médicas

**Objetivo:** entregar los medicamentos indicados en una receta médica, descontando el stock del kardex de forma segura y trazable, sin permitir dispensaciones parciales cuando falta stock.

**Actores:** Químico Farmacéutico, Médico (emite receta).

**Historias:**
- **HU-002 (seleccionada):** Dispensar recetas médicas descontando stock por lote FEFO y rechazar la operación cuando no hay stock suficiente.
- HU-006: Anular o devolver una receta dispensada con reposición de stock.

**Criterios de éxito:** una receta con stock suficiente cambia a estado `DISPENSADA` y descuenta el kardex; una receta sin stock suficiente permanece `PENDIENTE` y no descuenta ningún medicamento.

## EP-03: Historia clínica del paciente

**Objetivo:** registrar cada atención médica con signos vitales, diagnóstico y tratamiento validados, garantizando una historia clínica confiable y consultable.

**Actores:** Médico, Paciente (beneficiario).

**Historias:**
- **HU-003 (seleccionada):** Registrar la atención del paciente con validación de temperatura, presión arterial, frecuencia cardíaca y diagnóstico obligatorio.
- HU-007: Consultar el historial de atenciones por paciente.

**Criterios de éxito:** toda atención con datos válidos se almacena asociada al DNI del paciente; toda atención con datos fuera de rango o sin diagnóstico es rechazada sin persistir información.

## EP-04: Reportes, seguridad y administración

**Objetivo:** soportar la consulta de reportes gerenciales, la gestión de usuarios y el control de acceso por roles.

**Actores:** Administrador / Regente.

**Historias:**
- HU-008: Iniciar sesión con control de acceso por roles.
- HU-009: Generar reporte de movimientos de kardex y stock valorizado.
- HU-010: Generar reporte de atenciones y recetas dispensadas.

**Estado:** planificadas para una siguiente iteración; no forman parte del alcance evaluado en esta entrega.
