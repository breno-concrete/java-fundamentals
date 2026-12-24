package dev.breno.labs.week07;

import javax.swing.text.html.HTMLEditorKit;
import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<Item> itemList =  new ArrayList<>();
    private int totalInCent;


    public void add(Item item) {
        itemList.add(item);
    }

    public List<Item> getItemList(){
        return List.copyOf(itemList);
    }

    public int totalInCents() {
        int sum = 0;

        for (Item item : itemList) {
            sum += item.priceInCents();
        }

        return sum;
    }
}
