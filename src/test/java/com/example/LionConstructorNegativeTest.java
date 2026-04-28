package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class LionConstructorNegativeTest {
    private final String invalidSex;
    private final String expectedErrorMessage;
    private final Feline felineMock;

    public LionConstructorNegativeTest(String invalidSex, String expectedErrorMessage) {
        this.invalidSex = invalidSex;
        this.expectedErrorMessage = expectedErrorMessage;
        this.felineMock = Mockito.mock(Feline.class);
    }

    @Parameterized.Parameters(name = "Недопустимый пол: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Тест", "Используйте допустимые значения пола животного - самец или самка"}
        });
    }

    @Test
    public void testConstructorThrowsExceptionForInvalidSex() {
        try {
            new Lion(invalidSex, felineMock);
            fail("Ожидалось исключение для пола: " + invalidSex);
        } catch (Exception e) {
            assertTrue(e.getMessage().contains(expectedErrorMessage));
        }
    }
}