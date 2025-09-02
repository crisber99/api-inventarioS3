FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/*.jar app.jar
COPY src/main/resources/Wallet_P2SUYGGRKD0ABZMH /app/wallet/
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]