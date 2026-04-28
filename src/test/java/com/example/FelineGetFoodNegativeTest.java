package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class FelineGetFoodNegativeTest {
    private final String kind;
    private final String expectedErrorMessage;
    private final Feline feline;

    public FelineGetFoodNegativeTest(String kind, String expectedErrorMessage) {
        this.kind = kind;
        this.expectedErrorMessage = expectedErrorMessage;
        this.feline = new Feline();
    }

    @Parameterized.Parameters(name = "Недопустимый вид: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Рыба", "Неизвестный вид животного"}
        });
    }

    @Test
    public void testGetFoodThrowsExceptionForUnknownKind() {
        try {
            feline.getFood(kind);
            fail("Ожидалось исключение для вида: " + kind);
        } catch (Exception e) {
            assertTrue(e.getMessage().contains(expectedErrorMessage));
        }
    }
}