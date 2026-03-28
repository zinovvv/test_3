package simulator;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- ФУТБОЛЬНЫЙ СИМУЛЯТОР ---");
        
        Team t1 = new Team("Спартак", 80, 70);
        Team t2 = new Team("Зенит", 85, 75);
        
        // Передаем реальный рандом
        Match match = new Match(t1, t2, new RealRandom());
        
        System.out.println("Матч начался: " + t1.getName() + " vs " + t2.getName());
        
        while (match.getCurrentMinute() < 90) {
            int oldHome = match.getHomeScore();
            int oldAway = match.getAwayScore();
            
            match.tick();
            
            // Если счет изменился — выводим сообщение о голе
            if (match.getHomeScore() > oldHome) {
                System.out.println("Мин " + match.getCurrentMinute() + ": ГОЛ! " + t1.getName() + " забивает!");
            }
            if (match.getAwayScore() > oldAway) {
                System.out.println("Мин " + match.getCurrentMinute() + ": ГОЛ! " + t2.getName() + " забивает!");
            }
        }
        
        System.out.println("--- МАТЧ ОКОНЧЕН ---");
        System.out.println("Итоговый счет: " + match.getHomeScore() + ":" + match.getAwayScore());
    }
}