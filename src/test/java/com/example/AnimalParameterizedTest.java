package com.example;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class AnimalParameterizedTest {
    private final String kind;
    private final List<String> expected;
    private final boolean shouldThrow;
    private final Animal animal = new Animal();

    public AnimalParameterizedTest(String kind, List<String> expected, boolean shouldThrow) {
        this.kind = kind;
        this.expected = expected;
        this.shouldThrow = shouldThrow;
    }

    @Parameterized.Parameters(name = "Вид: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Травоядное", List.of("Трава", "Различные растения"), false},
                {"Хищник",     List.of("Животные", "Птицы", "Рыба"), false},
                {"Птица",      null, true}
        });
    }

    @Test
    public void testGetFoodBranches() throws Exception {
        if (shouldThrow) {
            try {
                animal.getFood(kind);
                fail("Ожидалось исключение");
            } catch (Exception e) {
                assertTrue(e.getMessage().contains("Неизвестный вид животного"));
            }
        } else {
            assertEquals(expected, animal.getFood(kind));
        }
    }
}