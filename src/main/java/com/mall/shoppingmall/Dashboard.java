package com.mall.shoppingmall;

public class Dashboard {

    private long totalOwners;
    private long activeOwners;
    private long inactiveOwners;
    private double totalRevenue;
    private int totalOrders;

    public Dashboard() {
    }

    public Dashboard(long totalOwners, long activeOwners, double totalRevenue, int totalOrders) {
        this.totalOwners = totalOwners;
        this.activeOwners = activeOwners;
        this.inactiveOwners = totalOwners - activeOwners; 
        this.totalRevenue = totalRevenue;
        this.totalOrders = totalOrders;
    }

    public long getTotalOwners() { return totalOwners; }
    public void setTotalOwners(long totalOwners) { this.totalOwners = totalOwners; }

    public long getActiveOwners() { return activeOwners; }
    public void setActiveOwners(long activeOwners) { this.activeOwners = activeOwners; }

    public long getInactiveOwners() { return inactiveOwners; }
    public void setInactiveOwners(long inactiveOwners) { this.inactiveOwners = inactiveOwners; }

    public double getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(double totalRevenue) { this.totalRevenue = totalRevenue; }

    public int getTotalOrders() { return totalOrders; }
    public void setTotalOrders(int totalOrders) { this.totalOrders = totalOrders; }
}
