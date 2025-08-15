package com.example.inventory.model;

public class InventoryEvent {
    private String sku;
    private String location;
    private int delta; // + for restock, - for sale
    private long timestamp;

    public InventoryEvent() {}

    public InventoryEvent(String sku, String location, int delta, long timestamp) {
        this.sku = sku;
        this.location = location;
        this.delta = delta;
        this.timestamp = timestamp;
    }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public int getDelta() { return delta; }
    public void setDelta(int delta) { this.delta = delta; }
    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
