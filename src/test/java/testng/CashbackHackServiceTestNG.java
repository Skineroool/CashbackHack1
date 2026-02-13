package testng;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.netology.service.CashbackHackService;

public class CashbackHackServiceTestNG {

    @Test
    public void shouldRemainFor900() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(900);
        int expected = 100;
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldRemainFor1000() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1000);
        int expected = 0;
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void failingTest() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1100);
        int expected = 1000; // Намеренно падающий тест
        Assert.assertEquals(actual, expected);
    }
}
