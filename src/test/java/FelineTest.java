import com.example.Feline;
import org.junit.Assert;
import org.junit.Test;

import java.util.List;

public class FelineTest {

    Feline feline = new Feline();

    @Test
    public void eatMeatTest() throws Exception {
        List<String> meat = feline.eatMeat();
        Assert.assertEquals((List.of("Животные", "Птицы", "Рыба")), meat);
    }

    @Test
    public void getFamilyTest() {
        String family = feline.getFamily();
        Assert.assertEquals("Кошачьи", family);
    }

    @Test
    public void getKittensWithoutParametersTest() {
        int kittens = feline.getKittens();
        Assert.assertEquals(1, kittens);
    }

    @Test
    public void getKittensTest() {
        int kittensCount = feline.getKittens(4);
        Assert.assertEquals(4, kittensCount);
    }
}