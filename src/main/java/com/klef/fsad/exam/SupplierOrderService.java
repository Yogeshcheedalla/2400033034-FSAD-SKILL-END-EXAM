package com.klef.fsad.exam;

import java.util.List;

public interface SupplierOrderService {
    String addSupplierOrder(SupplierOrder order);
    List<SupplierOrder> getAllSupplierOrders();
}
