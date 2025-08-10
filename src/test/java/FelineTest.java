import com.example.Feline;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class FelineTest {

    @Spy
    Feline feline;

    @Test
    public void eatMeatTest() throws Exception {
        List<String> meat = feline.eatMeat();
        Mockito.verify(feline).getFood("Хищник");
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
        Mockito.verify(feline).getKittens(1);
        Assert.assertEquals(1, kittens);

    }

    @Test
    public void getKittensTest() {
        int kittensCount = feline.getKittens(4);
        Assert.assertEquals(4, kittensCount);
    }
}
