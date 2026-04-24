FROM openjdk:11.0.7-jdk
FROM gradle:8.2.1-jdk11 AS build-env
RUN mkdir -p /root/dev/DBHandler
WORKDIR /root/dev/DBHandler
COPY . /root/dev/DBHandler
RUN rm -rf /root/dev/DBHandler/build
RUN gradle build
FROM openjdk:11.0.7-jre
WORKDIR /root/
COPY --from=build-env /root/dev/DBHandler/build/libs/group12.DBHandler-all.jar .
CMD ["java", "-jar", "group12.DBHandler-all.jar"]