package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SupplierOrderServiceImpl implements SupplierOrderService {
    @Autowired
    private SupplierOrderRepository repository;

    @Override
    public String addSupplierOrder(SupplierOrder order) {
        repository.save(order);
        return "Supplier Order Added Successfully";
    }

    @Override
    public List<SupplierOrder> getAllSupplierOrders() {
        return repository.findAll();
    }
}
