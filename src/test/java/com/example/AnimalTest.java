package com.example;
import org.junit.Test;
import static org.junit.Assert.*;

public class AnimalTest {
    private final Animal animal = new Animal();

    @Test
    public void testGetFamily() {
        assertEquals("Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи",
                animal.getFamily());
    }
}