package com.biterplate.srms.observer;

import com.biterplate.srms.model.Order;

public class ManagerDashboard implements OrderObserver {
    @Override
    public void onOrderUpdated(Order order) {
        System.out.printf("  [Manager Dashboard] Order #%d updated -> %s  (Table %d, Staff: %s)%n",
                order.getId(), order.getStatus(), order.getTableNumber(), order.getStaffId());
    }
}
