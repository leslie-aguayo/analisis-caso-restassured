# Pruebas automatizadas de API REST con REST Assured (ReqRes)

Suite de pruebas **funcionales y negativas** contra la API pública **reqres.in** usando **Java + JUnit 5 + REST Assured**.

## Requisitos
- Java 17+
- Maven 3.8+

## Configuración
ReqRes exige API key vía header `x-api-key`. El proyecto la toma de:
- Propiedad de Maven `-DREQRES_API_KEY=...`, o
- Variable de entorno `REQRES_API_KEY`.

Si no especificas nada, usa la clave pública **`reqres-free-v1`**.

También puedes cambiar el host/basePath:
- `-DBASE_URI=https://reqres.in`
- `-DBASE_PATH=/api`

---

## Cómo ejecutar

mvn clean test -DtrimStackTrace=false

## Reportes 
Los resultados de Surefire quedan en:
target/surefire-reports/

