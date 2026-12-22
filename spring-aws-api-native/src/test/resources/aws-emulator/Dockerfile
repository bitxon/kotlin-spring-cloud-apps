# AWS publishes no prebuilt AWS Emulator image, only RPM/DEB packages: build one
FROM public.ecr.aws/amazonlinux/amazonlinux:2023-minimal
# awscli-2: emulator image has no AWS CLI (needed by init scripts)
RUN rpm -i "https://downloads.aws.com/aws-emulator/packages/aws-emulator/LTS/latest/aws-emulator-$(uname -m).rpm" \
 && dnf install -y awscli-2 && dnf clean all \
 && mkdir -p /home/emulator/.aws/emulator && chown -R 1000 /home/emulator
USER 1000
ENV HOME=/home/emulator EMULATOR_TELEMETRY=off
EXPOSE 9297
# 0.0.0.0: reachable via published port; --auth off: accept any credentials (default: random keys per run)
ENTRYPOINT ["aws-emulator", "-b", "0.0.0.0", "--auth", "off"]
