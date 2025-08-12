import com.example.Alex;
import com.example.Feline;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class AlexTest {

    @Mock
    Feline feline;

    @Test
    public void getKittensTest() throws Exception {
        Alex alex = new Alex(feline);
        int kittens = alex.getKittens();
        Assert.assertEquals(0, kittens);
    }

    @Test
    public void doesHaveManeTest() throws Exception {
        Alex alex = new Alex(feline);
        Assert.assertTrue(alex.doesHaveMane());
    }

    @Test
    public void getFoodTest() throws Exception {
        Alex alex = new Alex(feline);
        Mockito.when(feline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        List<String> food = alex.getFood();
        Assert.assertEquals((List.of("Животные", "Птицы", "Рыба")), food);
    }

    @Test
    public void getFriendsTest() throws Exception {
        Alex alex = new Alex(feline);
        List<String> friends = alex.getFriends();
        Assert.assertEquals((List.of("Марти", "Глория", "Мелман")), friends);
    }

    @Test
    public void getPlaceOfLivingTest() throws Exception {
        Alex alex = new Alex(feline);
        String place = alex.getPlaceOfLiving();
        Assert.assertEquals("Нью-Йоркский зоопарк", place);
    }
}