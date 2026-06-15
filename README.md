# OpenCart UI Automation

Framework de automatización UI para OpenCart usando **Java 17**, **Maven**, **Selenium WebDriver**, **Cucumber** y **JUnit 4**.

## Estructura

```text
src/test/java
├── core        # Configuración y ciclo de vida del WebDriver
├── hooks       # Hooks de Cucumber: setup, teardown y screenshot en fallo
├── pages       # Page Objects
├── runner      # Runner de Cucumber
├── stepdefs    # Step definitions
└── utils       # Utilidades reutilizables

src/test/resources
├── config      # Configuración externa del framework
├── data        # Datos de prueba
└── features    # Escenarios Gherkin
```

## Requisitos

- Java 17+
- Maven 3.8+
- Chrome, Firefox o Edge instalado

## Ejecución

Ejecutar todos los escenarios:

```bash
mvn clean test
```

Ejecutar en modo headless:

```bash
mvn clean test -Dheadless=true
```

Cambiar navegador:

```bash
mvn clean test -Dbrowser=firefox
mvn clean test -Dbrowser=edge
```

Cambiar URL base:

```bash
mvn clean test -Dbase.url=http://opencart.abstracta.us/
```

## Reportes

Al finalizar la ejecución se generan reportes en:

```text
target/cucumber-reports/cucumber.html
target/cucumber-reports/cucumber.json
target/cucumber-reports/cucumber.xml
```

## Buenas prácticas aplicadas

- Sin `Thread.sleep`; se usan esperas explícitas.
- Sin estado compartido por archivo `index.txt`.
- Navegador configurable por propiedades o parámetros Maven.
- `ThreadLocal<WebDriver>` preparado para futura ejecución paralela.
- Page Object Model.
- Screenshots automáticos en escenarios fallidos.
- Reportes HTML, JSON y JUnit XML.
- `.gitignore` limpio para evitar subir artefactos generados.
