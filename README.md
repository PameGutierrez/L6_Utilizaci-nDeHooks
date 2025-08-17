# L6_UtilizaciónDeHooks (Cucumber + Selenium)

Proyecto base para **utilizar Hooks (@Before/@After) en Cucumber**, mantener los Steps limpios y ejecutar escenarios de login.

## Requisitos
- Java 231+ (JDK)
- Maven 3.8+
- Google Chrome instalado
- VS Code con extensiones: *Extension Pack for Java* y *Maven for Java* (opcional)

## Cómo abrir en VS Code
1. Descarga y descomprime el ZIP.
2. Abre la carpeta en VS Code.
3. VS Code detectará el proyecto Maven automáticamente.

## Ejecutar las pruebas
- Desde consola en la raíz del proyecto:
```bash
mvn test
```
- O desde VS Code: ejecuta la configuración **"JUnit - Cucumber Runner"** o corre la clase `runner.TestRunner`.

> **Nota:** La URL y localizadores son de ejemplo. Ajusta `StepsLogin.java` a tu aplicación (URL y selectores).

## Estructura
```
src/
 └─ test/
    ├─ java/
    │  ├─ runner/
    │  │  └─ TestRunner.java
    │  └─ steps/
    │     ├─ Hooks.java
    │     └─ StepsLogin.java
    └─ resources/
       └─ features/
          └─ Login.feature
```

**Compatibilidad:** Configurado para Java 23 (maven-compiler-plugin y surefire 3.2.5).
                    Configurado con OrangeHRM Demo (https://opensource-demo.orangehrmlive.com). Corre `mvn test` y verás un login exitoso y otro fallido.