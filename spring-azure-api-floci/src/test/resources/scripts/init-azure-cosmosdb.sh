#!/bin/sh
# Floci Azure has no init hooks: executed by FlociAzContainerExt (tests) or `setup` service (docker compose)
# Floci accepts any Cosmos auth signature, so plain curl is enough
ENDPOINT=${FLOCI_AZ_ENDPOINT:-http://localhost:4577}/devstoreaccount1-cosmos

cosmos() { # <path> <body> [partition-key]
  curl -sS -o /dev/null -w "%{http_code} $1\n" -X POST "$ENDPOINT/$1" \
    -H "Content-Type: application/json" -H "x-ms-version: 2018-12-31" \
    -H "x-ms-date: $(date -u '+%a, %d %b %Y %H:%M:%S GMT')" -H "Authorization: type%3Dmaster%26ver%3D1.0%26sig%3Dfloci" \
    ${3:+-H "x-ms-documentdb-partitionkey: [\"$3\"]"} --data "$2"
}

echo "Creating CosmosDB database and container..."

cosmos dbs '{"id":"student-database"}'
cosmos dbs/student-database/colls '{"id":"students","partitionKey":{"paths":["/name"],"kind":"Hash"}}'

cosmos dbs/student-database/colls/students/docs '{"id":"1","name":"Alice","status":"A"}'   Alice
cosmos dbs/student-database/colls/students/docs '{"id":"2","name":"Bob","status":"G"}'     Bob
cosmos dbs/student-database/colls/students/docs '{"id":"3","name":"Charlie","status":"I"}' Charlie
cosmos dbs/student-database/colls/students/docs '{"id":"4","name":"David","status":"E"}'   David
cosmos dbs/student-database/colls/students/docs '{"id":"5","name":"Eve","status":"A"}'     Eve

echo "CosmosDB database and container created."
