# Plan de pruebas — DBUN-Salud

## 1. Objetivo y alcance

Verificar mediante pruebas BDD que las reglas de admisión, derivación y kardex con señales de vencimiento funcionan según los criterios de aceptación de HU-001, HU-002 y HU-003.

## 2. Estrategia

| Nivel | Técnica | Herramienta |
|---|---|---|
| Criterios de aceptación | BDD con lenguaje Gherkin en español | Cucumber 7.20.1 |
| Ejecución | JUnit Platform Suite | JUnit Platform 1.11.3 |
| Construcción | Maven | `mvn clean test` |
| Integración continua | Workflow GitHub Actions | `.github/workflows/ci.yml` y `gherkin-tests.yml` |

## 3. Entorno de pruebas

- Java: JDK 17.
- Maven: 3.9 o superior.
- Fecha de referencia de los escenarios: **2026-06-15** (inyectada en los servicios para evitar dependencia del reloj).
- Paquete de pruebas: `com.dbunsalud` y `com.dbunsalud.steps`.

## 4. Casos de prueba

| ID | Feature | Escenario | Resultado esperado |
|---|---|---|---|
| CP-01 | admision | Admitir estudiante | Admisión ADMITIDO con enfermero asignado |
| CP-02 | admision | Admitir docente | Admisión registrada con tipo DOCENTE |
| CP-03 | admision | Sin código universitario | Rechazo por código obligatorio |
| CP-04 | admision | DNI inválido | Rechazo por DNI inválido |
| CP-05 | admision | Segunda admisión activa | Rechazo por admisión activa existente |
| CP-06 | derivacion | Derivar a especialidad diferente | Derivación PENDIENTE, prioridad URGENTE |
| CP-07 | derivacion | Prioridad normal | Derivación PENDIENTE, prioridad NORMAL |
| CP-08 | derivacion | Paciente no admitido | Rechazo por falta de admisión |
| CP-09 | derivacion | Misma especialidad | Rechazo por especialidad destino igual |
| CP-10 | derivacion | Sin motivo | Rechazo por motivo obligatorio |
| CP-11 | kardex-vencimiento | Lote próximo a vencer | Señal CRITICO a 10 días y sugerencia |
| CP-12 | kardex-vencimiento | Clasificación por días | CRITICO 5, ALTO 25, MEDIO 47 días |
| CP-13 | kardex-vencimiento | Vencimiento lejano | Sin señal en ventana de 30 días |
| CP-14 | kardex-vencimiento | Stock bajo mínimo | Stock 15 y sugerencia por stock mínimo |
| CP-15 | kardex-vencimiento | Salida FEFO | L-008 queda en 10, L-007 queda en 50 |

## 5. Criterios de entrada y salida

**Entrada:** código compilable, features y step definitions disponibles, dependencias Maven resueltas.

**Salida:** 15 escenarios ejecutados, 0 fallidos, 0 errores y 0 omitidos; evidencia en consola y reporte HTML de Cucumber.

## 6. Resultado de la ejecución

```text
Tests run: 15, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## 7. Gestión de defectos

El defecto registrado en el issue #10 (reabastecimiento no sugerido cuando existía un lote próximo a vencer) fue corregido y cubierto por CP-11 dentro de HU-003.
