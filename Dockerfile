# ==================================================
# ETAPE 1 : CONSTRUCTION DE L'APPLICATION
# ==================================================
FROM maven:3.10.0-eclipse-temurin-25 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# ==================================================
# ETAPE 2 : SERVEUR WILDFLY
# ==================================================
FROM quay.io/wildfly/wildfly:42.0.0.Final-jdk25

ENV JBOSS_HOME=/opt/jboss/wildfly

USER root

# Installation de curl
RUN microdnf install -y curl && microdnf clean all

# Installation du pilote PostgreSQL
RUN mkdir -p $JBOSS_HOME/modules/org/postgresql/jdbc/main

RUN curl -fL \
    https://repo.maven.apache.org/maven2/org/postgresql/postgresql/42.7.14/postgresql-42.7.14.jar \
    -o $JBOSS_HOME/modules/org/postgresql/jdbc/main/postgresql.jar

RUN printf '%s\n' \
    '<?xml version="1.0" encoding="UTF-8"?>' \
    '<module xmlns="urn:jboss:module:1.9" name="org.postgresql.jdbc">' \
    '  <resources>' \
    '    <resource-root path="postgresql.jar"/>' \
    '  </resources>' \
    '  <dependencies>' \
    '    <module name="wildflyee.api"/>' \
    '    <module name="java.se"/>' \
    '    <module name="java.xml" export="true"/>' \
    '    <module name="java.xml.crypto" export="true"/>' \
    '    <module name="jdk.xml.dom" export="true"/>' \
    '    <module name="jakarta.transaction.api"/>' \
    '  </dependencies>' \
    '</module>' \
    > $JBOSS_HOME/modules/org/postgresql/jdbc/main/module.xml

# Déploiement de MYEXAM
COPY --from=build /app/target/MyExam-test-1.0-SNAPSHOT.war \
    $JBOSS_HOME/standalone/deployments/ROOT.war

# Scripts de démarrage
RUN mkdir -p /opt/myexam

COPY docker/entrypoint.sh /opt/myexam/entrypoint.sh
COPY docker/configure-datasource.cli /opt/myexam/configure-datasource.cli

RUN chmod +x /opt/myexam/entrypoint.sh

EXPOSE 10000

USER jboss

ENTRYPOINT ["/opt/myexam/entrypoint.sh"]
