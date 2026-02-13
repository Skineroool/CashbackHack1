package junit4;

import org.junit.Test;
import org.junit.Assert;
import ru.netology.service.CashbackHackService;

public class CashbackHackServiceTestJUnit4 {

    @Test
    public void shouldRemainFor900() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(900);
        int expected = 100;
        Assert.assertEquals(expected, actual);
    }

    @Test
    public void shouldRemainFor1000() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1000);
        int expected = 0;
        Assert.assertEquals(expected, actual);
    }

    @Test
    public void failingTest() {
        CashbackHackService service = new CashbackHackService();
        int actual = service.remain(1100);
        int expected = 1000; // Намеренно падающий тест
        Assert.assertEquals(expected, actual);
    }
}
