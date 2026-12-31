package dev.breno.labs.week08;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ShipmentFileReader {


    public List<Shipment> read(Path path) throws IOException {
        List<Shipment> shipments = new ArrayList<>();
        try(BufferedReader reader = Files.newBufferedReader(path)){

            String line = reader.readLine();
            while(line != null){
                String[] part = line.split(";");
                ShippingType type = ShippingType.valueOf(part[0]);
                int weight = Integer.parseInt(part[1]);
                shipments.add(new Shipment(type, weight));
                line = reader.readLine();
            }
        }

        return shipments;
    }
}
