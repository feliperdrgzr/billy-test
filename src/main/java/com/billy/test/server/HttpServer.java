package com.billy.test.server;
import com.billy.test.controller.CustomerController;
import io.undertow.Undertow;
import io.undertow.server.RoutingHandler;
import io.undertow.server.handlers.BlockingHandler;
import io.undertow.util.HttpString;

public class HttpServer {

    public void start() {
        CustomerController customerController = new CustomerController();

        RoutingHandler routes = new RoutingHandler()
                // CUSTOMERS
                .get("/customers", exchange -> customerController.findAll(exchange))
                .get("/customers/{id}", exchange -> customerController.get(exchange))
                .post("/customers", exchange -> customerController.create(exchange))
                .add(new HttpString("PATCH"), "/customers/{id}", exchange -> customerController.update(exchange))
                .delete("/customers/{id}", exchange -> customerController.delete(exchange));

        Undertow server = Undertow.builder()
                .addHttpListener(8080, "localhost")
                .setHandler(new BlockingHandler(routes))
                .build();

        server.start();
    }
}
