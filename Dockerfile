FROM eclipse-temurin:27-jre

WORKDIR /work
COPY --chown=1001:0 target/quarkus-app/ /work/

USER 1001
EXPOSE 8080
ENTRYPOINT ["java", "-Dquarkus.http.host=0.0.0.0", "-jar", "/work/quarkus-run.jar"]
