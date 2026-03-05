package com.billy.test;

import com.billy.test.server.HttpServer;


public class Application {

    public static void main(String[] args) {

        HttpServer server = new HttpServer();
        server.start();

        System.out.println("Server running on http://localhost:8080");
    }

}
