package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class CatTest {

    @Mock
    private Feline felineMock;

    @Test
    public void testGetSound() {
        Cat cat = new Cat(felineMock);
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    public void testGetFoodReturnsExpectedFood() throws Exception {
        Cat cat = new Cat(felineMock);
        List<String> expectedFood = List.of("мышка");
        when(felineMock.eatMeat()).thenReturn(expectedFood);

        assertEquals(expectedFood, cat.getFood());
    }

    @Test
    public void testGetFoodCallsEatMeat() throws Exception {
        Cat cat = new Cat(felineMock);
        cat.getFood();
        verify(felineMock).eatMeat();
    }
}