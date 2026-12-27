package dev.breno.labs.week08;

public enum ShippingType {
    STANDARD(1000, 100, 7),
    EXPRESS(2500, 250, 2),
    PICKUP(0, 0, 1);

    private final int base;

    private final int pricePerKg;

    private final int deliveryDays;

    ShippingType(int base, int pricePerKg, int deliveryDays){
        this.base = base;
        this.pricePerKg = pricePerKg;
        this.deliveryDays = deliveryDays;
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
}
