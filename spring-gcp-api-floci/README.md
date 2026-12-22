# Spring Cloud GCP

## Info
[Spring Cloud GCP](https://googlecloudplatform.github.io/spring-cloud-gcp/)\
[Floci GCP](https://floci.io/floci-gcp/)

## Start
1. Start Infrastructure
    ```shell
    docker compose up -d
    ```
2. Run Application
    ```shell
    gradle bootRun
    ```
---

## Test Application

1. Firestore Save & Read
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
All services share one endpoint `http://localhost:4588`.

### Firestore
Floci Firestore is gRPC-only (no REST API), use the application endpoints above.

### Pub/Sub
```shell
curl -sS "http://localhost:4588/v1/projects/your-project-id/topics" | jq
curl -sS "http://localhost:4588/v1/projects/your-project-id/subscriptions" | jq
```
```shell
curl -sS -X POST "http://localhost:4588/v1/projects/your-project-id/topics/student-updates:publish" \
  -H "Content-Type: application/json" \
  --data '{ "messages": [ { "data": "'$(echo -n '{"id":"11", "name":"Kate", "status":"A"}' | base64)'" } ] }' | jq
```

### Storage
```shell
curl -sS "http://localhost:4588/storage/v1/b?project=your-project-id" | jq
```
```shell
curl -sS "http://localhost:4588/storage/v1/b/student-bucket/o" | jq
```
```shell
curl -sS "http://localhost:4588/storage/v1/b/student-bucket/o/diplomas-archive.json?alt=media" | jq
```
