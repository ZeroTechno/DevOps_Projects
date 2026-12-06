package com.codealpha.devops;

public class App {
    public String buildMessage(String serviceName, String status) {
        return "[" + serviceName.toUpperCase() + "] status: " + status;
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println(app.buildMessage("codealpha-java-service", "READY"));
    }
}
