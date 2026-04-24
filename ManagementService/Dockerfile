FROM openjdk:11.0.7-jdk
FROM gradle:8.2.1-jdk11 AS build-env
RUN mkdir -p /root/dev/ManagementService
WORKDIR /root/dev/ManagementService
COPY . /root/dev/ManagementService
RUN rm -rf /root/dev/ManagementService/build
RUN gradle build

FROM openjdk:11.0.7-jre
WORKDIR /root/
COPY --from=build-env /root/dev/ManagementService/build/libs/group12.ManagementService-all.jar .
CMD ["java", "-jar", "group12.ManagementService-all.jar"]