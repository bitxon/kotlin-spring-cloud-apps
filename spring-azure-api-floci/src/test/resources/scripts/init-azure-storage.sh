#!/bin/sh
# Floci Azure has no init hooks: executed by FlociAzContainerExt (tests) or `setup` service (docker compose)
ENDPOINT=${FLOCI_AZ_ENDPOINT:-http://localhost:4577}/devstoreaccount1

echo "Creating Blob container..."

curl -sS -o /dev/null -w "%{http_code} student-container\n" -X PUT "$ENDPOINT/student-container?restype=container" \
  -H "x-ms-version: 2023-11-03" -H "x-ms-date: $(date -u '+%a, %d %b %Y %H:%M:%S GMT')"

echo "Blob container created."
