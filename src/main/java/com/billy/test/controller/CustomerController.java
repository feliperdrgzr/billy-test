package com.billy.test.controller;

import com.billy.test.model.Customer;
import com.billy.test.service.CustomerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.undertow.server.HttpServerExchange;
import io.undertow.util.Headers;
import io.undertow.util.StatusCodes;

import java.io.InputStream;
import java.util.Deque;
import java.util.Map;

public class CustomerController {
    private final CustomerService service = new CustomerService();
    private final ObjectMapper mapper = new ObjectMapper();

    /**
     * CREA UN NUEVO CUSTOMER
     * @param exchange
     * @throws Exception
     */
    public void create(HttpServerExchange exchange) throws Exception {

        InputStream is = exchange.getInputStream();
        Customer customer = mapper.readValue(is, Customer.class);

        service.create(customer);

        exchange.getResponseSender().send(mapper.writeValueAsString(customer));
    }

    /**
     * BUSCA TODOS LOS REGISTROS DE CUSTOMERS
     * @param exchange
     */
    public void findAll(HttpServerExchange exchange) {
        try {
            setJson(exchange);
            exchange.setStatusCode(StatusCodes.OK);
            exchange.getResponseSender().send(mapper.writeValueAsString(service.findAll()));
        } catch (Exception e) {
            internalError(exchange, e);
        }
    }

    /**
     * Obtiene un registro por su id
     * @param exchange
     * @throws Exception
     */
    public void get(HttpServerExchange exchange) throws Exception {
        String path = exchange.getRequestPath();
        String[] parts = path.split("/");
        String idStr = parts[parts.length - 1];

        Long id = Long.parseLong(idStr);

        Customer customer = service.find(id);

        if (customer == null) {
            exchange.setStatusCode(StatusCodes.NOT_FOUND);
            exchange.getResponseHeaders().put(Headers.CONTENT_TYPE, "application/json");
            exchange.getResponseSender().send(
                    mapper.writeValueAsString(Map.of("message", "Customer not found", "id", id))
            );
            return;
        }

        exchange.setStatusCode(StatusCodes.OK);
        exchange.getResponseHeaders().put(Headers.CONTENT_TYPE, "application/json");
        exchange.getResponseSender().send(mapper.writeValueAsString(customer));
    }

    /**
     * metodo que updatea el codigo
     * @param exchange
     */
    public void update(HttpServerExchange exchange) {

        // id desde el path (tu parse manual está OK)
        String path = exchange.getRequestPath(); // /customers/3
        String[] parts = path.split("/");
        String idStr = parts[parts.length - 1];

        long id;
        try {
            id = Long.parseLong(idStr);
        } catch (NumberFormatException e) {
            jsonSafe(exchange, StatusCodes.BAD_REQUEST, Map.of("error", "Bad Request", "message", "Invalid id: " + idStr));
            return;
        }

        // ✅ leer body completo como string (no InputStream)
        exchange.getRequestReceiver().receiveFullString((ex, body) -> {
            try {
                if (body == null || body.isBlank()) {
                    jsonSafe(ex, StatusCodes.BAD_REQUEST, Map.of("error", "Bad Request", "message", "Empty body"));
                    return;
                }

                Customer req = mapper.readValue(body, Customer.class);

                // el id manda el path (recomendado)
                req.setId(id);

                Customer updated = service.update(id, req);

                if (updated == null) {
                    jsonSafe(ex, StatusCodes.NOT_FOUND, Map.of("error", "Not Found", "message", "Customer not found", "id", id));
                    return;
                }

                jsonSafe(ex, StatusCodes.OK, updated);

            } catch (Exception e) {
                e.printStackTrace();
                jsonSafe(ex, StatusCodes.BAD_REQUEST, Map.of("error", "Bad Request", "message", e.getMessage()));
            }
        });
    }

    // DELETE /customers/{id}
    public void delete(HttpServerExchange exchange) throws Exception {
        try {
            String path = exchange.getRequestPath();
            String[] parts = path.split("/");
            String idStr = parts[parts.length - 1];

            Long id = Long.parseLong(idStr);
            service.delete(id);

        } catch (IllegalArgumentException e) {
            json(exchange, StatusCodes.BAD_REQUEST, Map.of("error", "Bad Request", "message", e.getMessage()));
        } catch (Exception e) {
            internalError(exchange, e);
        }
    }

    // ----------------- helpers -----------------

    private Long readPathId(HttpServerExchange exchange) {
        Deque<String> dq = exchange.getPathParameters().get("id");
        if (dq == null || dq.isEmpty()) {
            throw new IllegalArgumentException("Missing path param: id");
        }
        try {
            return Long.parseLong(dq.getFirst());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid id: " + dq.getFirst());
        }
    }

    private void jsonSafe(HttpServerExchange exchange, int status, Object body) {
        try {
            exchange.getResponseHeaders().put(Headers.CONTENT_TYPE, "application/json; charset=utf-8");
            exchange.setStatusCode(status);
            exchange.getResponseSender().send(mapper.writeValueAsString(body));
        } catch (Exception e) {
            exchange.setStatusCode(StatusCodes.INTERNAL_SERVER_ERROR);
        }
    }

    private void setJson(HttpServerExchange exchange) {
        exchange.getResponseHeaders().put(Headers.CONTENT_TYPE, "application/json; charset=utf-8");
    }

    private void json(HttpServerExchange exchange, int status, Object body) throws Exception {
        setJson(exchange);
        exchange.setStatusCode(status);
        exchange.getResponseSender().send(mapper.writeValueAsString(body));
    }

    private void internalError(HttpServerExchange exchange, Exception e) {
        e.printStackTrace();
        try {
            json(exchange, StatusCodes.INTERNAL_SERVER_ERROR, Map.of(
                    "error", "Internal Server Error",
                    "message", e.getMessage()
            ));
        } catch (Exception ignored) {
            exchange.setStatusCode(StatusCodes.INTERNAL_SERVER_ERROR);
        }
    }
}
