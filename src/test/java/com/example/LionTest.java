package com.example;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    private Animal animalMock;

    @Test
    public void testGetKittens_Feline() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        when(felineMock.getKittens()).thenReturn(3);

        Lion lion = new Lion("Самец", felineMock);
        assertEquals(3, lion.getKittens());
        verify(felineMock).getKittens();
    }

    @Test
    public void testGetKittens_NonFeline_ReturnsZero() throws Exception {
        Animal nonFelineMock = Mockito.mock(Animal.class);
        Lion lion = new Lion("Самец", nonFelineMock);

        assertEquals(0, lion.getKittens());
    }

    @Test
    public void testDoesHaveMane_Male() throws Exception {
        Lion lion = new Lion("Самец", animalMock);
        assertTrue(lion.doesHaveMane());
    }

    @Test
    public void testDoesHaveMane_Female() throws Exception {
        Lion lion = new Lion("Самка", animalMock);
        assertFalse(lion.doesHaveMane());
    }

    @Test
    public void testGetFood() throws Exception {
        List<String> expected = List.of("Зебра");
        when(animalMock.getFood("Хищник")).thenReturn(expected);

        Lion lion = new Lion("Самец", animalMock);
        assertEquals(expected, lion.getFood());
        verify(animalMock).getFood("Хищник");
    }

    @Test
    public void testConstructor_InvalidSex_ThrowsException() {
        try {
            new Lion("Неизвестно", animalMock);
            fail("Ожидалось исключение");
        } catch (Exception e) {
            assertTrue(e.getMessage().contains("Используйте допустимые значения пола"));
        }
    }
}