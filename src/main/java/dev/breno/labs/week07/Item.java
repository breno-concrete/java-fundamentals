package dev.breno.labs.week07;

public record Item(String name, int priceInCents) {
    public Item {
        if(priceInCents < 0){
            throw new IllegalArgumentException();
        }

    }
}
