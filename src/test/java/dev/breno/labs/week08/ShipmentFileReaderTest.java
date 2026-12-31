package dev.breno.labs.week08;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShipmentFileReaderTest {

    @TempDir
    Path folder;

    ShipmentFileReader reader = new ShipmentFileReader();

    @Test
    void readsEveryShipment() throws IOException {
        Path file = folder.resolve("shipment.txt");
        Files.writeString(file, "STANDARD;4\nPICKUP;20\n");

        List<Shipment> shipmentList = reader.read(file);

        assertEquals(2, shipmentList.size());
        assertEquals(ShippingType.STANDARD, shipmentList.getFirst().getShippingType());
        assertEquals(4, shipmentList.getFirst().getWeight());
        assertEquals(ShippingType.PICKUP, shipmentList.get(1).getShippingType());
        assertEquals(20, shipmentList.get(1).getWeight());
    }


    @Test
    void readsEmptyFile() throws IOException {
        Path file = folder.resolve("shipment.txt");
        Files.writeString(file, "");
        List<Shipment> shipmentList = reader.read(file);

        assertTrue(shipmentList.isEmpty());

    }


    @Test
    void throwsWhenNoFile() throws IOException {
        Path file = folder.resolve("shipment.txt");

        assertThrows(NoSuchFileException.class, () -> reader.read(file));

    }
}