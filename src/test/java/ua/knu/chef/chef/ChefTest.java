package ua.knu.chef.chef;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.knu.chef.io.VegetableSource;
import ua.knu.chef.model.FruitVegetable;
import ua.knu.chef.model.RootVegetable;
import ua.knu.chef.salad.Salad;

@ExtendWith(MockitoExtension.class)
class ChefTest {

    @Mock
    private VegetableSource source;

    @Test
    void shouldPrepareSaladFromSource() throws IOException {
        when(source.loadVegetables()).thenReturn(List.of(
                new RootVegetable("Морква", 100, 40),
                new FruitVegetable("Огірок", 200, 15)));

        Salad salad = new Chef("Олег").prepareSalad("Літній", source);

        assertEquals("Літній", salad.getName());
        assertEquals(2, salad.getIngredients().size());
        assertEquals(70.0, salad.getTotalCalories(), 1e-9);
        verify(source).loadVegetables();
    }

    @Test
    void shouldPropagateIoErrors() throws IOException {
        when(source.loadVegetables()).thenThrow(new IOException("немає файлу"));
        Chef chef = new Chef("Олег");
        assertThrows(IOException.class, () -> chef.prepareSalad("Літній", source));
    }

    @Test
    void shouldExposeTrimmedName() {
        assertEquals("Олег", new Chef(" Олег ").getName());
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class, () -> new Chef(" "));
    }

    @Test
    void shouldRejectNullName() {
        assertThrows(IllegalArgumentException.class, () -> new Chef(null));
    }
}