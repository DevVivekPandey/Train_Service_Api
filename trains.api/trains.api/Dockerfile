FROM openjdk:17


COPY target/sb_docker_app.jar /user/app/


WORKDIR /user/app


ENTRYPOINT ["java","-jar","sb_docker_app.jar"]
