package com.example;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class FelineParameterizedTest {
    private final String kind;
    private final List<String> expected;
    private final boolean shouldThrow;
    private final Feline feline = new Feline();

    public FelineParameterizedTest(String kind, List<String> expected, boolean shouldThrow) {
        this.kind = kind;
        this.expected = expected;
        this.shouldThrow = shouldThrow;
    }

    @Parameterized.Parameters(name = "Feline.getFood вид: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Травоядное", List.of("Трава", "Различные растения"), false},
                {"Хищник",     List.of("Животные", "Птицы", "Рыба"), false},
                {"Рыба",       null, true}
        });
    }

    @Test
    public void testGetFoodBranches() throws Exception {
        if (shouldThrow) {
            try {
                feline.getFood(kind);
                fail("Ожидалось исключение");
            } catch (Exception e) {
                assertTrue(e.getMessage().contains("Неизвестный вид животного"));
            }
        } else {
            assertEquals(expected, feline.getFood(kind));
        }
    }
}