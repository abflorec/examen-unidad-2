# Definition of Done (DoD) — DBUN-Salud

Una historia se considera terminada cuando cumple todos los puntos:

- [x] Código de dominio y servicio implementado en el paquete correspondiente (`com.dbunsalud`).
- [x] Criterios de aceptación automatizados como escenarios Gherkin con step definitions.
- [x] `mvn clean test` se ejecuta sin errores ni escenarios omitidos.
- [x] Pruebas de regresión ejecutadas: **15 de 15** escenarios aprobados.
- [x] Código revisado mediante Pull Request y checks de GitHub Actions en verde.
- [x] Documentación de la historia, matriz de trazabilidad y backlog actualizados.
- [x] Issue relacionado cerrado o referenciado desde el PR.

## Evidencia de cierre

| Historia | PR | Escenarios | Estado |
|---|---|---:|---|
| HU-001 Admisión | #12 | 5/5 | Terminada |
| HU-002 Derivación | #13 | 5/5 | Terminada |
| HU-003 Kardex y vencimientos | #14 | 5/5 | Terminada |
| Documentación y cierre | #15 | N/A | Terminada |

## Comando de verificación

```bash
mvn clean test
```

Resultado de referencia: `Tests run: 15, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS`.
