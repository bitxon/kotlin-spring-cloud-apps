#!/bin/sh
# Floci GCP "ready" hook (-compat image bundles curl)
ENDPOINT=http://localhost:4588
PROJECT=your-project-id

encode() { printf '%s' "$1" | base64 | tr -d '\n'; }

echo "Creating Pub/Sub topic and subscription..."

curl -sS -X PUT "$ENDPOINT/v1/projects/$PROJECT/topics/student-updates"

curl -sS -X PUT "$ENDPOINT/v1/projects/$PROJECT/subscriptions/student-updates-subscription" \
  -H "Content-Type: application/json" --data '{ "topic": "projects/'"$PROJECT"'/topics/student-updates" }'

curl -sS -X POST "$ENDPOINT/v1/projects/$PROJECT/topics/student-updates:publish" \
  -H "Content-Type: application/json" \
  --data '{
    "messages": [
      { "data": "'"$(encode '{"id":"6",  "name":"Frank", "status":"A"}')"'" },
      { "data": "'"$(encode '{"id":"7",  "name":"Grace", "status":"G"}')"'" },
      { "data": "'"$(encode '{"id":"8",  "name":"Helen", "status":"I"}')"'" },
      { "data": "'"$(encode '{"id":"9",  "name":"Ivan",  "status":"E"}')"'" },
      { "data": "'"$(encode '{"id":"10", "name":"Jack",  "status":"A"}')"'" }
    ]
  }'

echo "Pub/Sub topic and subscription created."
