# Serenity REST Screenplay API Automation

Indicar que las pruebas se ejecutan contra la API pública de Swagger Petstore:

## 2. API utilizada para las pruebas

Las pruebas consumen la API pública de Swagger Petstore y que es necesario que la API esté disponible para ejecutar correctamente las pruebas.

Base URL utilizada:

https://petstore.swagger.io/v2

## 3. Requisitos Previos

Para ejecutar el proyecto se necesita:

- Java 17 o superior
- Gradle (usando el wrapper incluido gradlew)

## 4. Ejecución de Pruebas

Desde la raíz del proyecto ejecutar:

Linux / Mac:

./gradlew clean test

Windows:

gradlew clean test

Esto ejecutará todas las pruebas automatizadas de API.

## 5. Reportes de Ejecución

Serenity BDD genera reportes detallados que documentan:

El reporte puede visualizarse en:

target/site/serenity/index.html
