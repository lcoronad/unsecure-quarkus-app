# unsecure-quarkus-app

Proyecto Quarkus **intencionalmente vulnerable** para demos de Trivy (SCA) y OpenGrep (SAST) con el agente de triage.

## Dependencias vulnerables (Trivy → `pom.xml`)

| Paquete | Versión | CVE demo |
|---------|---------|----------|
| `log4j-core` | 2.14.1 | CVE-2021-44228 (Log4Shell) |
| `jackson-databind` | 2.9.8 | CVE-2019-14379, CVE-2020-8840, … |
| `jackson-core` | 2.13.4 | CVE-2025-52999 (fix en 2.15.0) |

## Endpoints vulnerables (OpenGrep → `.semgrep/demo-java.yaml`)

| Clase | Ruta | CWE | Descripción |
|-------|------|-----|-------------|
| `UserResource` | `GET /util/ping?ip=` | CWE-78 | Command injection (`Runtime.exec`) |
| `SqlResource` | `GET /db/user?name=` | CWE-89 | SQL injection |
| `FileResource` | `GET /files/read?path=` | CWE-22 | Path traversal |
| `DeserializationResource` | `POST /api/import` | CWE-502 | Jackson `enableDefaultTyping()` |

## Escaneo local

```bash
mvn compile -DskipTests

# SCA
trivy fs --format json --output trivy-results.json .

# SAST (requiere semgrep/opengrep instalado)
semgrep scan --config=p/java --config=.semgrep/demo-java.yaml --sarif --output opengrep-results.sarif .
```

## Notas para el pipeline

- OpenGrep usa `p/java` + `.semgrep/demo-java.yaml` (reglas OSS no incluyen command injection por defecto).
- Incluir cambios en `pom.xml` **y** en `.java` en el mismo PR para que el agente reporte SCA y SAST.

**No desplegar en producción.**
