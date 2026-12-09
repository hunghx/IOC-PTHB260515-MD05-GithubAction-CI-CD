package ra.edu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BmiServiceTests {

    private BmiService bmiService;

    @BeforeEach
    void setUp() {
        bmiService = new BmiService();
    }

    @Test
    void shouldClassifyUnderweight() {
        BmiService.BmiResult result = bmiService.calculate(50, 170);

        assertEquals(17.3, result.bmi());
        assertEquals("Thiếu cân", result.category());
    }

    @Test
    void shouldClassifyNormalWeight() {
        BmiService.BmiResult result = bmiService.calculate(68, 170);

        assertEquals(23.5, result.bmi());
        assertEquals("Bình thường", result.category());
    }

    @Test
    void shouldClassifyOverweight() {
        BmiService.BmiResult result = bmiService.calculate(85, 170);

        assertEquals(29.4, result.bmi());
        assertEquals("Thừa cân", result.category());
    }

    @Test
    void shouldClassifyObesity() {
        BmiService.BmiResult result = bmiService.calculate(100, 170);

        assertEquals(34.6, result.bmi());
        assertEquals("Béo phì", result.category());
    }

    @Test
    void shouldRejectZeroWeight() {
        assertThrows(IllegalArgumentException.class, () -> bmiService.calculate(0, 170));
    }

    @Test
    void shouldRejectNegativeHeight() {
        assertThrows(IllegalArgumentException.class, () -> bmiService.calculate(68, -170));
    }
}
