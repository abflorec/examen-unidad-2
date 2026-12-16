# Sprint 1 - Planificación y Sprint Backlog

## 1. Información del Sprint

| Campo | Valor |
|---|---|
| **Sprint** | Sprint 1 |
| **Duración** | 2 semanas (01/06/2026 - 14/06/2026) |
| **Objetivo del Sprint** | Disponer de la base del repositorio (estructura, plantillas, CI) y entregar el módulo de kardex confiable por lotes con descuento FEFO y alertas. |
| **Equipo** | 4 integrantes (PO, SM/DevOps, Backend, QA/Frontend) |
| **Capacidad** | 60 horas (4 integrantes × ~7.5 h/semana × 2 semanas) |
| **Velocidad planificada** | 8 Story Points (HU-001) + tareas técnicas |
| **Fecha de Sprint Planning** | 01/06/2026 (2 horas) |
| **Participantes** | Product Owner, Scrum Master, Backend Developer, QA Engineer |

## 2. Sprint Planning

### Entradas
- Product Backlog priorizado (`docs/product-backlog/backlog.md`).
- Ficha HU-001 y evaluación INVEST.
- Definition of Ready y Definition of Done.
- Criterios de calidad y arquitectura acordados por el equipo.

### Desarrollo de la reunión
1. El Product Owner explicó el objetivo del producto y priorizó HU-001 como el requerimiento más crítico.
2. El equipo revisó la ficha HU-001, sus reglas de negocio y los escenarios Gherkin propuestos.
3. Se verificó el cumplimiento del DoR y se estimó HU-001 en 8 Story Points.
4. El equipo descompuso HU-001 y las actividades habilitantes (repositorio, plantillas, CI) en tareas de 2 a 14 horas.
5. Se confirmó la capacidad de 60 horas y se comprometió un total de 49 horas de Sprint Backlog.
6. Se identificaron dependencias y riesgos: configuración de GitHub Actions, disponibilidad del equipo por evaluaciones y necesidad de datos de prueba controlados.

### Decisiones
- HU-001 es el único ítem funcional comprometido; el resto son tareas técnicas necesarias para la trazabilidad y la integración continua.
- Los escenarios Gherkin se escriben antes del código (BDD) y se automatizan con Cucumber.
- La rama de trabajo será `feature/HU-001-kardex` y se integrará mediante Pull Request revisado.

## 3. Sprint Backlog

| ID | Tarea | HU | Responsable | Horas | Estado | Evidencia |
|---|---|---|---|---|---|---|
| SB-101 | Diseñar la estructura del repositorio, plantillas de issues/PR, CODEOWNERS y estrategia de ramas | — | SM/DevOps | 6 | Hecho | `.github/`, `README.md` |
| SB-102 | Configurar workflows de GitHub Actions (`ci.yml`, `gherkin-tests.yml`) | — | SM/DevOps | 5 | Hecho | `.github/workflows/` |
| SB-103 | Implementar `Lote`, `MovimientoKardex` y `KardexService` (entradas, salidas FEFO, saldos, alertas) | HU-001 | Backend | 14 | Hecho | `src/main/java/.../KardexService.java` |
| SB-104 | Implementar `kardex.feature` y `KardexSteps` (6 escenarios) | HU-001 | QA | 10 | Hecho | `tests/features/kardex.feature`, `KardexSteps.java` |
| SB-105 | Ejecutar, corregir y validar los escenarios de kardex | HU-001 | QA | 6 | Hecho | Reporte Cucumber (`11/11` global) |
| SB-106 | Documentar HU-001, INVEST, trazabilidad y checklist DoD | HU-001 | PO | 5 | Hecho | `docs/user-stories/HU-001.md`, `docs/quality/` |
| SB-107 | Revisión del PR #2, demostración y cierre del Sprint | HU-001 | PO / SM | 3 | Hecho | `docs/issues-prs.md` |
| **Total** | | | | **49 h** | **100%** | |

## 4. Criterios de aceptación comprometidos

Los 6 escenarios de `tests/features/kardex.feature`:

1. Registrar la entrada de un lote y actualizar el kardex.
2. Descontar primero el lote más próximo a vencer (FEFO).
3. Distribuir una salida entre varios lotes cuando el primero no alcanza.
4. Rechazar una salida cuando no hay stock suficiente.
5. Generar alerta de vencimiento próximo.
6. Generar alerta de stock mínimo.

## 5. Riesgos y dependencias del Sprint

| Riesgo / Dependencia | Impacto | Acción tomada |
|---|---|---|
| Curva de aprendizaje de Cucumber/Gherkin | Medio | El QA preparó los step definitions base y se revisó en pareja. |
| Diferencias de configuración regional en pruebas con decimales | Medio | Se documentó el uso de cadenas para temperatura en HU-003; en kardex no hay decimales. |
| Disponibilidad del equipo por evaluaciones | Medio | Se priorizaron tareas críticas al inicio de la semana. |
| CI sin repositorio remoto durante el desarrollo local | Bajo | Se validó el pipeline con `mvn clean verify` local y se dejaron los workflows listos. |

## 6. Sprint Review (resultado)

- **Incremento demostrado:** registro de entradas y salidas de kardex por lote, descuento FEFO, rechazo por stock insuficiente y alertas de vencimiento/stock mínimo.
- **Pruebas:** 6 escenarios de kardex aprobados; el total del proyecto al cierre del Sprint 1 es 6/6.
- **Aceptación:** el Product Owner aceptó los criterios de aceptación de HU-001.
- **Estado:** HU-001 marcada como **Done** según la Definition of Done.

## 7. Retrospectiva del Sprint

**¿Qué salió bien?**
- La definición temprana de reglas de negocio evitó retrabajos en la lógica FEFO.
- Los escenarios Gherkin sirvieron como especificación viva y guiaron la implementación.

**¿Qué se puede mejorar?**
- Escribir primero los datos de prueba (lotes y fechas) para acelerar la automatización.
- Dividir las tareas de documentación en entregables más pequeños.

**Acciones para el Sprint 2:**
- Reutilizar `KardexService` en la dispensación sin duplicar lógica.
- Incorporar una prueba de regresión para el bug #10 (descuento parcial).
