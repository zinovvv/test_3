package simulator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MatchTest {

    @Test
    void matchCreationTest() {
        // Пытаемся создать матч
        Match match = new Match();
        
        // Проверяем, что объект создался
        Assertions.assertNotNull(match);
        
        // Проверяем, что начальный счет 0:0
        Assertions.assertEquals(0, match.getHomeScore());
        Assertions.assertEquals(0, match.getAwayScore());
    }

    @Test
    void matchTimeTickTest() {
        Match match = new Match();
        
        // В начале матча время равно 0
        Assertions.assertEquals(0, match.getCurrentMinute());
        
        // Симулируем 1 минуту
        match.tick();
        
        // Время должно стать 1
        Assertions.assertEquals(1, match.getCurrentMinute());
    }
}