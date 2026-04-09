package sudoku.view;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DifficultyEnumTest {

    @Test
    void testEnumNames() {
        //test enum names are correct
        assertEquals("EASY", DifficultyEnum.EASY.name());
        assertEquals("MEDIUM", DifficultyEnum.MEDIUM.name());
        assertEquals("HARD", DifficultyEnum.HARD.name());
    }

}