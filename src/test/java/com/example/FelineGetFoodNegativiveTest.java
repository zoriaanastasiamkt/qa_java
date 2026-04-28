package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class FelineGetFoodNegativiveTest {
    private final String kind;
    private final List<String> expected;
    private final Feline feline;

    public FelineGetFoodNegativiveTest(String kind, List<String> expected) {
        this.kind = kind;
        this.expected = expected;
        this.feline = new Feline();
    }

    @Parameterized.Parameters(name = "Вид: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Травоядное", List.of("Трава", "Различные растения")},
                {"Хищник",     List.of("Животные", "Птицы", "Рыба")}
        });
    }

    @Test
    public void testGetFoodReturnsExpectedList() throws Exception {
        assertEquals(expected, feline.getFood(kind));
    }
}