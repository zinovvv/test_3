package simulator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MatchTest {

    @Test
    void matchCreationTest() {
        Team t1 = new Team("A", 1, 1);
        Team t2 = new Team("B", 1, 1);
        // Мок, который ничего не делает (не приводит к голам)
        RandomGenerator dummyRandom = bound -> 99; 
        
        Match match = new Match(t1, t2, dummyRandom);
        
        Assertions.assertNotNull(match);
        Assertions.assertEquals(0, match.getHomeScore());
        Assertions.assertEquals(0, match.getAwayScore());
    }

    @Test
    void matchTimeTickTest() {
        Team t1 = new Team("A", 1, 1);
        Team t2 = new Team("B", 1, 1);
        RandomGenerator dummyRandom = bound -> 99; 
        
        Match match = new Match(t1, t2, dummyRandom);
        
        Assertions.assertEquals(0, match.getCurrentMinute());
        match.tick();
        Assertions.assertEquals(1, match.getCurrentMinute());
    }

    @Test
    void matchTeamsTest() {
        Team spartak = new Team("Спартак", 80, 60);
        Team zenit = new Team("Зенит", 85, 70);
        RandomGenerator dummyRandom = bound -> 99; 
        
        Match match = new Match(spartak, zenit, dummyRandom);
        
        Assertions.assertEquals("Спартак", match.getHomeTeam().getName());
        Assertions.assertEquals("Зенит", match.getAwayTeam().getName());
    }

    @Test
    void matchHomeTeamScoresGoalTest() {
        Team home = new Team("Спартак", 80, 50);
        Team away = new Team("Зенит", 80, 50);
        
        // Создаем MOCK-объект (подставной генератор)
        // Допустим, если он возвращает 0, значит сработала логика гола хозяев
        RandomGenerator mockRandom = new RandomGenerator() {
            @Override
            public int nextInt(int bound) {
                return 0; 
            }
        };
        
        // Передаем генератор третьим параметром
        Match match = new Match(home, away, mockRandom);
        
        // Проверяем начальный счет
        Assertions.assertEquals(0, match.getHomeScore());
        
        // Симулируем минуту матча
        match.tick();
        
        // Ожидаем, что счет стал 1:0, так как генератор выдал идеальное число для гола
        Assertions.assertEquals(1, match.getHomeScore());
    }

    @Test
    void matchAwayTeamScoresGoalTest() {
        Team home = new Team("A", 50, 50); // homeChance = 5
        Team away = new Team("B", 50, 50); // awayChance = 5
        
        // Ставим 7, так как 7 >= 5 (не гол дома) и 7 < 10 (гол гостей)
        RandomGenerator mockRandom = bound -> 7; 
        Match match = new Match(home, away, mockRandom);

        match.tick();

        Assertions.assertEquals(0, match.getHomeScore());
        Assertions.assertEquals(1, match.getAwayScore());
    }

    @Test
    void matchNoGoalTest() {
        Team home = new Team("A", 50, 50);
        Team away = new Team("B", 50, 50);
        // Мок: при 50 никто не забивает
        RandomGenerator mockRandom = bound -> 500;
        Match match = new Match(home, away, mockRandom);

        match.tick();

        Assertions.assertEquals(0, match.getHomeScore());
        Assertions.assertEquals(0, match.getAwayScore());
    }

    @Test
    void matchStatsInfluenceGoalTest() {
        // Сильная атака против слабой защиты
        Team strongHome = new Team("Strong", 100, 50);
        Team weakAway = new Team("Weak", 50, 10);
        
        // Разница (Атака 100 - Защита 10) = 90
        // Допустим, гол при dice < разница
        // Если выпало 50 — это гол
        RandomGenerator mockRandom = bound -> 50; 
        Match match = new Match(strongHome, weakAway, mockRandom);

        match.tick();

        // Ожидаем гол из-за превосходства в классе
        Assertions.assertEquals(1, match.getHomeScore());
    }
}