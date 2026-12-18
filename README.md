# microservice-java-quarkus

## Docker

Con Java 27 y Maven instalados:

```sh
mvn package
docker build -t bank-auth .
docker run --rm -p 8080:8080 \
  -e OIDC_AUTH_SERVER_URL -e OIDC_CLIENT_ID -e OIDC_CLIENT_SECRET \
  bank-auth
```

Antes de ejecutar el contenedor, configura las variables de entorno
`OIDC_AUTH_SERVER_URL`, `OIDC_CLIENT_ID` y `OIDC_CLIENT_SECRET`.