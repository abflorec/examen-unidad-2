# Sprint 2 - Planificación y Sprint Backlog

## 1. Información del Sprint

| Campo | Valor |
|---|---|
| **Sprint** | Sprint 2 |
| **Duración** | 2 semanas (15/06/2026 - 28/06/2026) |
| **Objetivo del Sprint** | Implementar la dispensación de recetas con descuento FEFO y el registro validado de la historia clínica, cerrando la trazabilidad, el costeo y la matriz de riesgos del proyecto. |
| **Equipo** | 4 integrantes (PO, SM/DevOps, Backend, QA/Frontend) |
| **Capacidad** | 72 horas (4 integrantes × 9 h/semana × 2 semanas) |
| **Velocidad planificada** | 10 Story Points (HU-002 + HU-003) + tareas de cierre |
| **Fecha de Sprint Planning** | 15/06/2026 (2 horas) |
| **Participantes** | Product Owner, Scrum Master, Backend Developer, QA Engineer |

## 2. Sprint Planning

### Entradas
- Incremento del Sprint 1 (HU-001 terminada).
- Product Backlog priorizado: HU-002 y HU-003.
- Fichas de historia y evaluaciones INVEST.
- Lecciones aprendidas de la retrospectiva del Sprint 1.

### Desarrollo de la reunión
1. El Product Owner presentó el objetivo del Sprint y priorizó HU-002 y HU-003 por su aporte al flujo completo de atención y dispensación.
2. Se revisó el DoR de ambas historias; ambas cumplían.
3. El equipo estimó HU-002 en 5 SP y HU-003 en 5 SP, total 10 SP.
4. Se descompusieron ambas historias en tareas y se incluyó una tarea de cierre documental (costeo, riesgos, trazabilidad).
5. Se verificó la capacidad de 72 horas y se comprometió un Sprint Backlog de 72 horas.
6. Se identificaron riesgos: dependencia de HU-001 para la dispensación, bug de descuento parcial detectado en diseño y necesidad de datos clínicos válidos.

### Decisiones
- La dispensación reutiliza `KardexService` para el descuento FEFO, garantizando una única fuente de verdad del stock.
- La validación de stock de la receta se realiza antes de descontar cualquier medicamento (regla todo o nada).
- La historia clínica valida los signos vitales antes de persistir; una atención inválida no deja rastro.
- Ramas: `feature/HU-002-dispensacion` y `feature/HU-003-historia-clinica`; integración mediante PR revisados.

## 3. Sprint Backlog

| ID | Tarea | HU | Responsable | Horas | Estado | Evidencia |
|---|---|---|---|---|---|---|
| SB-201 | Implementar `Receta`, `ItemReceta` y `DispensacionService` (validación previa y descuento FEFO) | HU-002 | Backend | 14 | Hecho | `src/main/java/.../DispensacionService.java` |
| SB-202 | Implementar `dispensacion.feature` y `DispensacionSteps` (2 escenarios) | HU-002 | QA | 10 | Hecho | `tests/features/dispensacion.feature` |
| SB-203 | Corregir bug #10 (descuento parcial al rechazar receta) y agregar prueba de regresión | HU-002 | Backend / QA | 4 | Hecho | Escenario "Rechazar la dispensación sin descontar stock..." |
| SB-204 | Documentar HU-002, INVEST y trazabilidad | HU-002 | PO | 3 | Hecho | `docs/user-stories/HU-002.md` |
| SB-205 | Revisión del PR #3 y demostración en Sprint Review | HU-002 | PO / SM | 2 | Hecho | `docs/issues-prs.md` |
| SB-206 | Implementar `AtencionClinica`, `HistoriaClinicaService` y validaciones clínicas | HU-003 | Backend | 14 | Hecho | `src/main/java/.../HistoriaClinicaService.java` |
| SB-207 | Implementar `historia-clinica.feature` y `HistoriaClinicaSteps` (3 escenarios) | HU-003 | QA | 10 | Hecho | `tests/features/historia-clinica.feature` |
| SB-208 | Ejecutar y validar los escenarios de historia clínica | HU-003 | QA | 4 | Hecho | Reporte Cucumber (`11/11` global) |
| SB-209 | Documentar HU-003, INVEST y trazabilidad | HU-003 | PO | 3 | Hecho | `docs/user-stories/HU-003.md` |
| SB-210 | Revisión del PR #4 y demostración en Sprint Review | HU-003 | PO / SM | 2 | Hecho | `docs/issues-prs.md` |
| SB-211 | Integrar costeo por hitos, matriz de riesgos y cierre de matriz de trazabilidad | — | PO / SM | 6 | Hecho | `docs/management/costos.md`, `riesgos.md`, `docs/testing/traceability-matrix.md` |
| **Total** | | | | **72 h** | **100%** | |

## 4. Criterios de aceptación comprometidos

### HU-002 - Dispensación (2 escenarios)
1. Dispensar una receta con stock suficiente (estado `DISPENSADA`, descuento de stock y salida en kardex).
2. Rechazar la dispensación sin descontar stock si falta un medicamento (estado `PENDIENTE`, stocks intactos, sin salidas).

### HU-003 - Historia clínica (3 escenarios)
1. Registrar una atención con signos vitales y diagnóstico válidos.
2. Rechazar una atención con temperatura fuera de rango.
3. Rechazar una atención sin diagnóstico.

## 5. Riesgos y dependencias del Sprint

| Riesgo / Dependencia | Impacto | Acción tomada |
|---|---|---|
| Dependencia de HU-001 para descontar stock | Alto | Se reutilizó el contrato público de `KardexService` y se probó la integración con los escenarios de dispensación. |
| Descuento parcial ante error en un ítem de la receta (bug #10) | Alto | Se validó el stock de todos los ítems antes de ejecutar la primera salida; se agregó escenario de regresión. |
| Formato decimal de temperatura según configuración regional | Medio | La temperatura se recibe como texto y se convierte explícitamente con `Double.parseDouble`. |
| Tiempo limitado para documentación de cierre | Medio | La tarea SB-211 se planificó desde el inicio del Sprint. |

## 6. Sprint Review (resultado)

- **Incremento demostrado:** dispensación de recetas con descuento FEFO y rechazo atómico; registro de historia clínica con validaciones; documentación de gestión completa.
- **Pruebas:** 5 escenarios nuevos aprobados; total acumulado **11/11 escenarios aprobados** (`mvn test`: 0 fallos, 0 errores).
- **Aceptación:** el Product Owner aceptó los criterios de aceptación de HU-002 y HU-003.
- **Estado:** HU-002 y HU-003 marcadas como **Done**.

## 7. Retrospectiva del Sprint

**¿Qué salió bien?**
- La reutilización de `KardexService` redujo el código duplicado y mantuvo consistente la regla FEFO.
- Los escenarios de rechazo permitieron detectar y corregir el bug de descuento parcial antes de la entrega.
- La integración de la documentación de trazabilidad, costeo y riesgos se completó dentro del Sprint.

**¿Qué se puede mejorar?**
- Automatizar la publicación del reporte HTML de Cucumber en GitHub Pages.
- Incorporar más validaciones de historia clínica (presión, frecuencia) como escenarios adicionales en la siguiente iteración.

**Acciones futuras:**
- Proteger la rama `main` con revisión obligatoria y checks de CI.
- Priorizar HU-008 (autenticación y roles) en el Sprint 3.
