package com.apiautomation.pojo_serializtion;

import java.util.List;

public class orderList {
    private List<orderItems> orders;

    public List<orderItems> getOrders() {
        return orders;
    }

    public void setOrders(List<orderItems> orders) {
        this.orders = orders;
    }
}
