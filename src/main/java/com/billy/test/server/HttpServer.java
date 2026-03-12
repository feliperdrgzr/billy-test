package com.billy.test.server;
import com.billy.test.controller.CustomerController;
import com.billy.test.controller.ItemController;
import io.undertow.Undertow;
import io.undertow.server.RoutingHandler;
import io.undertow.server.handlers.BlockingHandler;
import io.undertow.util.HttpString;

public class HttpServer {

    public void start() {
        CustomerController customerController = new CustomerController();
        ItemController itemController = new ItemController();

        RoutingHandler routes = new RoutingHandler()
                // CUSTOMERS
                .get("/customers", exchange -> customerController.findAll(exchange))
                .get("/customers/{id}", exchange -> customerController.get(exchange))
                .post("/customers", exchange -> customerController.create(exchange))
                .add(new HttpString("PATCH"), "/customers/{id}", exchange -> customerController.update(exchange))
                .delete("/customers/{id}", exchange -> customerController.delete(exchange))
                //item
                .get("/items", exchange -> itemController.findAll(exchange))
                .get("/items/{id}", exchange -> itemController.get(exchange))
                .post("/items", exchange -> itemController.create(exchange))
                .add(new HttpString("PATCH"), "/items/{id}", exchange -> itemController.update(exchange))
                .delete("/items/{id}", exchange -> itemController.delete(exchange));

        Undertow server = Undertow.builder()
                .addHttpListener(8080, "localhost")
                .setHandler(new BlockingHandler(routes))
                .build();

        server.start();
    }
}
