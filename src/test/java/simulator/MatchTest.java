package simulator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MatchTest {

    @Test
    void matchCreationTest() {
        Team t1 = new Team("A", 1, 1);
        Team t2 = new Team("B", 1, 1);
        Match match = new Match(t1, t2);
        
        Assertions.assertNotNull(match);
        Assertions.assertEquals(0, match.getHomeScore());
        Assertions.assertEquals(0, match.getAwayScore());
    }

    @Test
    void matchTimeTickTest() {
        Team t1 = new Team("A", 1, 1);
        Team t2 = new Team("B", 1, 1);
        Match match = new Match(t1, t2);
        
        Assertions.assertEquals(0, match.getCurrentMinute());
        match.tick();
        Assertions.assertEquals(1, match.getCurrentMinute());
    }

    @Test
    void matchTeamsTest() {
        // Создаем две команды
        Team spartak = new Team("Спартак", 80, 60);
        Team zenit = new Team("Зенит", 85, 70);
        
        // Передаем их в матч 
        Match match = new Match(spartak, zenit);
        
        // Проверяем, что матч запомнил команды
        Assertions.assertEquals("Спартак", match.getHomeTeam().getName());
        Assertions.assertEquals("Зенит", match.getAwayTeam().getName());
    }
}