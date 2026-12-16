# Product Backlog - FarmaSalud

## Criterios de selección de los 3 requerimientos más relevantes

Se seleccionaron HU-001, HU-002 y HU-003 porque cubren el flujo operativo crítico de la farmacia: **controlar el stock (kardex)**, **entregar medicamentos con receta (dispensación)** y **registrar la atención clínica del paciente (historia clínica)**. Las tres son de alto valor para el usuario, viables de implementar y testear en dos sprints, y permiten demostrar la trazabilidad completa solicitada.

## Product Backlog

| ID | Épica | Historia de usuario (resumen) | Prioridad | Estimación (SP) | Sprint | Estado |
|---|---|---|---|---|---|---|
| HU-001 | EP-01 Inventario y kardex | Registrar entradas y salidas de medicamentos por lote con saldo actualizado y alertas de vencimiento/stock mínimo. | Alta | 8 | Sprint 1 | Hecho |
| HU-002 | EP-02 Dispensación | Dispensar recetas médicas descontando stock FEFO y rechazar la dispensación cuando falta stock sin descontar parcialmente. | Alta | 5 | Sprint 2 | Hecho |
| HU-003 | EP-03 Historia clínica | Registrar la atención clínica del paciente con validación de signos vitales y diagnóstico obligatorio. | Alta | 5 | Sprint 2 | Hecho |
| HU-004 | EP-01 Inventario y kardex | Consultar el kardex histórico por medicamento y rango de fechas. | Media | 5 | Backlog | Pendiente |
| HU-005 | EP-01 Inventario y kardex | Registrar bajas por vencimiento o merma con sustento. | Media | 3 | Backlog | Pendiente |
| HU-006 | EP-02 Dispensación | Anular o devolver una receta dispensada con reposición de stock. | Media | 5 | Backlog | Pendiente |
| HU-007 | EP-03 Historia clínica | Consultar el historial de atenciones por paciente. | Media | 3 | Backlog | Pendiente |
| HU-008 | EP-04 Reportes y seguridad | Iniciar sesión con control de acceso por roles. | Alta | 5 | Backlog | Pendiente |
| HU-009 | EP-04 Reportes y seguridad | Generar reporte de movimientos de kardex y stock valorizado. | Baja | 5 | Backlog | Pendiente |
| HU-010 | EP-04 Reportes y seguridad | Generar reporte de atenciones y recetas dispensadas. | Baja | 3 | Backlog | Pendiente |

**Total del backlog:** 47 Story Points. **Comprometido en la entrega:** 18 SP (HU-001 + HU-002 + HU-003).

## Fichas detalladas de las historias seleccionadas

- [HU-001 - Kardex por lote y alertas](../user-stories/HU-001.md)
- [HU-002 - Dispensación de recetas FEFO](../user-stories/HU-002.md)
- [HU-003 - Registro de historia clínica](../user-stories/HU-003.md)

## Definition of Ready (resumen)

Una historia ingresa a un Sprint solo si cumple: valor claramente identificado, rol definido, criterios de aceptación en Gherkin, evaluación INVEST, estimación en Story Points, dependencias conocidas y DoR completo (ver [`docs/quality/DOR.md`](../quality/DOR.md)).

## Definition of Done (resumen)

Una historia se considera terminada cuando: el código está revisado y fusionado vía Pull Request, los escenarios BDD están automatizados y en verde, el pipeline CI está en verde, los criterios de aceptación están validados por el Product Owner y la documentación/trazabilidad está actualizada (ver [`docs/quality/DOD.md`](../quality/DOD.md)).
