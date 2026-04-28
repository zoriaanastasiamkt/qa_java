package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class LionConstructorPositiveTest {
    private final String sex;
    private final boolean expectedMane;
    private final Feline felineMock;

    public LionConstructorPositiveTest(String sex, boolean expectedMane) {
        this.sex = sex;
        this.expectedMane = expectedMane;
        this.felineMock = Mockito.mock(Feline.class);
    }

    @Parameterized.Parameters(name = "Пол: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Самец", true},
                {"Самка", false}
        });
    }

    @Test
    public void testConstructorSetsManeCorrectly() throws Exception {
        Lion lion = new Lion(sex, felineMock);
        assertEquals(expectedMane, lion.doesHaveMane());
    }
}