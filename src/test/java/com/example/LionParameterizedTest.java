package com.example;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class LionParameterizedTest {
    private final String sex;
    private final boolean expectedMane;
    private final boolean shouldThrow;
    private final Feline felineMock;

    public LionParameterizedTest(String sex, boolean expectedMane, boolean shouldThrow) {
        this.sex = sex;
        this.expectedMane = expectedMane;
        this.shouldThrow = shouldThrow;
        this.felineMock = Mockito.mock(Feline.class);
    }

    @Parameterized.Parameters(name = "Lion пол: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Самец", true, false},
                {"Самка", false, false},
                {"Тест",  false, true}
        });
    }

    @Test
    public void testConstructorBranches() {
        if (shouldThrow) {
            try {
                new Lion(sex, felineMock);
                fail("Ожидалось исключение");
            } catch (Exception e) {
                assertTrue(e.getMessage().contains("Используйте допустимые значения пола животного - самец или самка"));
            }
        } else {
            try {
                Lion lion = new Lion(sex, felineMock);
                assertEquals(expectedMane, lion.doesHaveMane());
            } catch (Exception e) {
                fail("Неожиданное исключение: " + e.getMessage());
            }
        }
    }
}