package ru.netology;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import ru.netology.service.CashbackHackService;

public class CashbackHackServiceTest {

    @Test
    public void shouldReturn0IfAmountIs1000() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1000);
        int expected = 0;

        assertEquals("Остаток равен нулю", expected, actual);
    }

    @Test
    public void shouldCalculateSmallerThanBoundary() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(900);
        int expected = 100;

        assertEquals("Остаток 100 при сумме 900", expected, actual);
    }

    @Test
    public void shouldCalculateBiggerThanBoundary() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1300);
        int expected = 700;

        assertEquals("Остаток 700 при сумме 1300", expected, actual);
    }

    @Test
    public void shouldCalculateZeroAmount() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(0);
        int expected = 1000;

        assertEquals("Остаток 1000 при сумме 0", expected, actual);
    }

    @Test
    public void shouldHandleNegativeAmount() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(-50);
        int expected = 1000;

        assertEquals("Остаток 1000 при отрицательной сумме", expected, actual);
    }

}
