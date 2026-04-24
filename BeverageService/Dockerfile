FROM openjdk:11.0.7-jdk
FROM gradle:8.2.1-jdk11 AS build-env
RUN mkdir -p /root/dev/docker
WORKDIR /root/dev/BeverageService
COPY . /root/dev/BeverageService
RUN rm -rf /root/dev/BeverageService/build
RUN gradle build
FROM openjdk:11.0.7-jre
WORKDIR /root/
COPY --from=build-env /root/dev/BeverageService/build/libs/group12.BeverageService-all.jar .
CMD ["java", "-jar", "group12.BeverageService-all.jar"]
