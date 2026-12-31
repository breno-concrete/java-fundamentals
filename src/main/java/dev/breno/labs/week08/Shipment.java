package dev.breno.labs.week08;

public class Shipment {

    private ShippingType shippingType;
    private int weight;
    private ShipmentStatus shipmentStatus;


    public int getWeight() {
        return weight;
    }

    public ShippingType getShippingType() {
        return shippingType;
    }

    public Shipment(ShippingType shippingType, int weight){
        this.shippingType = shippingType;

        if( weight < 0 || weight > shippingType.getMaxWeightKg()){
            throw new IllegalArgumentException("Weight not supported");
        }

        this.weight = weight;
        this.shipmentStatus = ShipmentStatus.CREATED;

    }

    public void dispatch(){
        if(shipmentStatus == ShipmentStatus.CREATED){
            shipmentStatus = ShipmentStatus.DISPATCHED;
            return;
        }
        throw new IllegalStateException("Shipment can't be dispatched twice");
    }



}
