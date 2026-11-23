#!/bin/bash
set -e

echo "======================================"
echo "       DEMARRAGE DE MYEXAM"
echo "======================================"

: "${DB_HOST:?Variable DB_HOST manquante}"
: "${DB_PORT:=5432}"
: "${DB_NAME:?Variable DB_NAME manquante}"
: "${DB_USER:?Variable DB_USER manquante}"
: "${DB_PASSWORD:?Variable DB_PASSWORD manquante}"

PORT="${PORT:-10000}"

echo "Configuration de la source de donnees..."

# Démarrage temporaire de WildFly en mode administration
"$JBOSS_HOME/bin/standalone.sh" \
    --admin-only \
    -bmanagement 127.0.0.1 \
    > /tmp/wildfly-init.log 2>&1 &

WILDFLY_PID=$!

# Attente de disponibilité du serveur
READY=0

for i in $(seq 1 60); do
    if "$JBOSS_HOME/bin/jboss-cli.sh" \
        --connect \
        --command=":read-attribute(name=server-state)" \
        > /dev/null 2>&1; then
        READY=1
        break
    fi

    sleep 2
done

if [ "$READY" -ne 1 ]; then
    cat /tmp/wildfly-init.log
    echo "Impossible de démarrer WildFly en mode administration."
    exit 1
fi

# Configuration PostgreSQL
"$JBOSS_HOME/bin/jboss-cli.sh" \
    --connect \
    --file=/opt/myexam/configure-datasource.cli

# Arrêt du serveur temporaire
"$JBOSS_HOME/bin/jboss-cli.sh" \
    --connect \
    --command=":shutdown"

wait "$WILDFLY_PID" || true

echo "Source de donnees configuree."
echo "Demarrage de MYEXAM sur le port $PORT..."

# Démarrage définitif
exec "$JBOSS_HOME/bin/standalone.sh" \
    -b 0.0.0.0 \
    -bmanagement 127.0.0.1 \
    -Djboss.http.port="$PORT"
