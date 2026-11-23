FROM eclipse-temurin:25.0.5.1_2-jdk

USER root
RUN addgroup --system --gid 10001 javauser
RUN useradd -ms /bin/bash -u 10001 -g javauser javauser
USER javauser:javauser
VOLUME /tmp
COPY build/libs/burgerlijke-stand-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
