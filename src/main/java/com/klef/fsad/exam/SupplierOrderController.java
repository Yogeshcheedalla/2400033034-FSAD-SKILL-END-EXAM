package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class SupplierOrderController {
    @Autowired
    private SupplierOrderService service;

    @PostMapping("/add")
    public String addOrder(@RequestBody SupplierOrder order) {
        return service.addSupplierOrder(order);
    }

    @GetMapping("/viewall")
    public List<SupplierOrder> viewAllOrders() {
        return service.getAllSupplierOrders();
    }
}
