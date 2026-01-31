package com.example.backend.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

    @GetMapping
    public Map<String, Object> getInvoice() {
        List<Item> items = new ArrayList<>(); // avoid null
        items.add(new Item("Laptop", 1200.0));
        items.add(new Item("Mouse", 25.0));

        Map<String, Object> response = new HashMap<>();
        response.put("items", items);

        return response;
    }

    static class Item {
        private String name;
        private double price;

        public Item(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() { return name; }
        public double getPrice() { return price; }
    }
}
