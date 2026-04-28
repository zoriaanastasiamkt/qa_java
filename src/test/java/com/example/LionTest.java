package com.example;

import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    private Feline felineMock;

    @Test
    public void testGetKittensReturnsExpectedCount() throws Exception {
        when(felineMock.getKittens()).thenReturn(3);
        Lion lion = new Lion("Самец", felineMock);
        assertEquals(3, lion.getKittens());
    }

    @Test
    public void testGetKittensCallsFelineGetKittens() throws Exception {
        Lion lion = new Lion("Самец", felineMock);
        lion.getKittens();
        verify(felineMock).getKittens();
    }

    @Test
    public void testDoesHaveManeMale() throws Exception {
        Lion lion = new Lion("Самец", felineMock);
        assertTrue(lion.doesHaveMane());
    }

    @Test
    public void testDoesHaveManeFemale() throws Exception {
        Lion lion = new Lion("Самка", felineMock);
        assertFalse(lion.doesHaveMane());
    }

    @Test
    public void testGetFoodReturnsExpectedFood() throws Exception {
        List<String> expected = List.of("Зебра");
        when(felineMock.getFood("Хищник")).thenReturn(expected);
        Lion lion = new Lion("Самец", felineMock);
        assertEquals(expected, lion.getFood());
    }

    @Test
    public void testGetFoodCallsFelineGetFood() throws Exception {
        Lion lion = new Lion("Самец", felineMock);
        lion.getFood();
        verify(felineMock).getFood("Хищник");
    }

    @Test
    public void testConstructorInvalidSexThrowsException() {
        try {
            new Lion("Неизвестно", felineMock);
            fail("Ожидалось исключение");
        } catch (Exception e) {
            assertTrue(e.getMessage().contains("Используйте допустимые значения пола"));
        }
    }
}