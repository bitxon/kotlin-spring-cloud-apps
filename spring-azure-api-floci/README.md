# Spring Cloud Azure

## Info
[Spring Cloud Azure](https://spring.io/projects/spring-cloud-azure)\
[Floci Azure](https://floci.io/floci-az/)

## Start
1. Start Infrastructure
    ```shell
    docker compose up -d
    ```
   Note: Event Hubs Kafka endpoint is a Redpanda sidecar started by Floci via docker socket (`floci-az-eventhubs-kafka`),
   if it stays after `docker compose down`, remove it: `docker rm -f floci-az-eventhubs-kafka`
2. Run Application
    ```shell
    gradle bootRun
    ```
---

## Test Application

1. CosmosDb Save & Read
    ```shell
    curl -sS -X POST 'http://localhost:8080/students' -H "Content-Type: application/json" \
      -d '{"id":"100", "name":"John Doe", "status":"A"}' | jq
    ```
    ```shell
    curl -sS -X GET 'http://localhost:8080/students/100' | jq
    ```

2. Storage Save & Read
    ```shell
    curl -sS -X POST 'http://localhost:8080/diplomas' -H "Content-Type: application/json" \
      -d '[{"student":"John Doe 1", "year":2001}, {"student":"John Doe 2", "year":2002}]' | jq
    ```
    ```shell
    curl -sS -X GET 'http://localhost:8080/diplomas' | jq
    ```
---

## Test Infrastructure
Floci accepts any key/signature, so plain `curl` works (only `x-ms-*` headers are needed).

### CosmosDb
```shell
curl -sS "http://localhost:4577/devstoreaccount1-cosmos/dbs/student-database/colls/students/docs" \
  -H "x-ms-version: 2018-12-31" -H "x-ms-date: $(date -u '+%a, %d %b %Y %H:%M:%S GMT')" \
  -H "Authorization: type%3Dmaster%26ver%3D1.0%26sig%3Dfloci" | jq '.Documents'
```

### Storage
```shell
curl -sS "http://localhost:4577/devstoreaccount1/student-container?restype=container&comp=list" \
  -H "x-ms-version: 2023-11-03" -H "x-ms-date: $(date -u '+%a, %d %b %Y %H:%M:%S GMT')"
```
```shell
curl -sS "http://localhost:4577/devstoreaccount1/student-container/diplomas-archive.json" \
  -H "x-ms-version: 2023-11-03" -H "x-ms-date: $(date -u '+%a, %d %b %Y %H:%M:%S GMT')" | jq
```

### EventHub (Kafka)
```shell
curl -sS "http://localhost:4577/devstoreaccount1-eventhub/kafka" | jq
```
```shell
echo '{"id":"11", "name":"Kate", "status":"A"}' | kcat -b localhost:9093 -t students-eventhub -P
```
