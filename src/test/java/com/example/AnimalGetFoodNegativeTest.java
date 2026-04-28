package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class AnimalGetFoodNegativeTest {
    private final String kind;
    private final String expectedErrorMessage;
    private final Animal animal;

    public AnimalGetFoodNegativeTest(String kind, String expectedErrorMessage) {
        this.kind = kind;
        this.expectedErrorMessage = expectedErrorMessage;
        this.animal = new Animal();
    }

    @Parameterized.Parameters(name = "Вид: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Птица", "Неизвестный вид животного"}
        });
    }

    @Test
    public void testGetFoodThrowsExceptionForUnknownKind() {
        try {
            animal.getFood(kind);
            fail("Ожидалось исключение для неизвестного вида: " + kind);
        } catch (Exception e) {
            assertTrue("Сообщение об ошибке не соответствует ожидаемому",
                    e.getMessage().contains(expectedErrorMessage));
        }
    }
}