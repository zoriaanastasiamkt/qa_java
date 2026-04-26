package com.example;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class FelineTest {
    private final Feline feline = new Feline();

    @Test
    public void testEatMeat() throws Exception {
        assertEquals(List.of("Животные", "Птицы", "Рыба"), feline.eatMeat());
    }

    @Test
    public void testGetFamily() {
        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void testGetKittens_NoArg() {
        assertEquals(1, feline.getKittens());
    }

    @Test
    public void testGetKittens_WithArg() {
        assertEquals(5, feline.getKittens(5));
    }
}