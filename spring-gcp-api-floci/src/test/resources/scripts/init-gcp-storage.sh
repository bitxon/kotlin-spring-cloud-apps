#!/bin/sh
# Floci GCP "ready" hook (-compat image bundles curl)
ENDPOINT=http://localhost:4588
PROJECT=your-project-id

echo "Creating GCS bucket..."

curl -sS -X POST "$ENDPOINT/storage/v1/b?project=$PROJECT" \
  -H "Content-Type: application/json" --data '{ "name": "student-bucket" }'

echo "GCS bucket created."
