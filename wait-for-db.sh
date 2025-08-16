#!/bin/bash
set -e

DB_HOST=${DB_HOST:-db}
DB_PORT=${DB_PORT:-3306}
DB_USER=${DB_USER:-root}
DB_PASSWORD=${DB_PASSWORD:-1991}

echo "Waiting for MySQL at $DB_HOST:$DB_PORT..."

until mysqladmin ping -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" --silent; do
    echo "Database not ready yet, waiting 3 seconds..."
    sleep 3
done

echo "Database is ready! Starting Tomcat..."
exec catalina.sh run
