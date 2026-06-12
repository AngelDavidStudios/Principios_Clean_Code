# Principios Clean Code — Revisión Integral de Código

Proyecto de Calidad de Software (Semana 12): revisión manual + automatizada de
`CManager.java` aplicando principios de Clean Code y herramientas de análisis
estático.

**Integrante:** David Rueda · **Entrega:** 16/06/2026

## Estructura del repositorio

```
.
├── before/   → Código ORIGINAL (sin refactorizar). Sobre este se ejecuta el
│              análisis automatizado: PMD, CPD y SonarQube.
└── after/    → Código REFACTORIZADO tras aplicar Clean Code (Fase 3).
```

Cada carpeta es un proyecto Maven independiente.

## Herramientas de análisis (plugins)

| Plugin | Propósito |
|--------|-----------|
| **PMD** | Análisis estático: naming, code style, bugs potenciales, diseño. |
| **CPD** (Copy/Paste Detector) | Detección de código duplicado. |
| **SonarQube Scanner** | Análisis integral de calidad y deuda técnica. |

## Cómo ejecutar el análisis (sobre `before/`)

```bash
cd before

# PMD + CPD (genera reportes en target/)
mvn pmd:pmd pmd:cpd

# SonarQube (requiere servidor local en http://localhost:9000)
mvn verify sonar:sonar -Dsonar.token=<TOKEN>
```
