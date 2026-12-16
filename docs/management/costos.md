# Gestión de costos — DBUN-Salud

## 1. Supuestos

- Proyecto académico de dos sprints de una semana, con cuatro integrantes.
- Tarifas referenciales por hora: desarrollo S/ 45, análisis/gestión S/ 40 e infraestructura/configuración S/ 50.
- Los importes están expresados en soles peruanos (S/).

## 2. Costo por entregable

| Hito | Entregable | Horas | Tarifa (S//h) | Costo (S/) |
|---|---|---:|---:|---:|
| H1 | Repositorio, Maven/Cucumber, CI y plantillas | 8 | 50 | 400.00 |
| H2 | Documentación de gestión, requisitos y backlog | 16 | 40 | 640.00 |
| H3 | HU-001 Admisión al servicio médico | 48 | 45 | 2,160.00 |
| H4 | HU-002 Derivación a especialistas | 40 | 45 | 1,800.00 |
| H5 | HU-003 Kardex con señales de vencimiento | 48 | 45 | 2,160.00 |
|  | **Subtotal** | **160** |  | **7,160.00** |
|  | Contingencia (10%) | 16 |  | 716.00 |
|  | **Total del proyecto** | **176** |  | **7,876.00** |

## 3. Costo por rol

| Rol | Horas | Participación | Costo (S/) |
|---|---:|---:|---:|
| Desarrollo / líder de proyecto | 96 | 54.5% | 4,320.00 |
| Análisis / Scrum Master | 40 | 22.7% | 1,600.00 |
| QA / pruebas | 28 | 15.9% | 1,260.00 |
| Configuración / CI | 12 | 6.8% | 696.00 |
| **Total** | **176** | **100%** | **7,876.00** |

> La distribución por rol incluye la contingencia de 16 horas prorrateada.

## 4. Relación costo–valor

- Las tres historias priorizadas (21 SP) representan el 90% de las horas productivas y cubren los tres procesos críticos del sistema.
- La automatización BDD de 15 escenarios reduce el costo de regresión manual en futuras iteraciones.
- La contingencia del 10% cubre correcciones como el defecto registrado en el issue #10.
