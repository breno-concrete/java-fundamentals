package dev.breno.labs.week08;

public enum ShippingType {
    STANDARD(1000, 100, 7, 30),
    EXPRESS(2500, 250, 2, 10),
    PICKUP(0, 0, 1, 50);

    private final int base;

    private final int pricePerKg;

    private final int deliveryDays;

    private final int  maxWeightKg;

    ShippingType(int base, int pricePerKg, int deliveryDays, int maxWeightKg){
        this.base = base;
        this.pricePerKg = pricePerKg;
        this.deliveryDays = deliveryDays;
        this.maxWeightKg = maxWeightKg;
    }

    int costInCents(int weight){

        if(weight < 0){
            throw new IllegalArgumentException("Valor inválido");
        }
        return base + pricePerKg * weight;
    }

    int deliveryDays() {
        return deliveryDays;
    }

    int getMaxWeightKg(){return maxWeightKg;}
}
