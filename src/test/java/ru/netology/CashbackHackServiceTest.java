package ru.netology;

import org.testng.annotations.Test;
import org.testng.Assert;
import ru.netology.service.CashbackHackService;

public class CashbackHackServiceTest {

    @Test(description = "Сумма равная границе")
    public void shouldReturn0IfAmountIs1000() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1000);
        int expected = 0;

        Assert.assertEquals(actual, expected, "Остаток должен быть 0 при сумме 1000");
    }

    @Test(description = "Сумма меньше границы")
    public void shouldCalculateSmallerThanBoundary() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(900);
        int expected = 100;

        Assert.assertEquals(actual, expected, "Остаток 100 при сумме 900");
    }

    @Test(description = "Сумма больше границы")
    public void shouldCalculateBiggerThanBoundary() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1300);
        int expected = 700;

        Assert.assertEquals(actual, expected, "Остаток 700 при сумме 1300");
    }

    @Test(description = "Сумма равна нулю")
    public void shouldCalculateZeroAmount() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(0);
        int expected = 1000;

        Assert.assertEquals(actual, expected, "Остаток 1000 при сумме 0");
    }

    @Test(description = "Сумма является отрицательным числом")
    public void shouldHandleNegativeAmount() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(-50);
        int expected = 1000;

        Assert.assertEquals(actual, expected, "Остаток 1000 при отрицательной сумме");
    }

}
