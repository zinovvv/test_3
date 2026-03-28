package simulator;

public class Match {
    
    private Team homeTeam;
    private Team awayTeam;
    private RandomGenerator random;
    
    private int currentMinute = 0;
    private int homeScore = 0;
    private int awayScore = 0;

    public Match(Team homeTeam, Team awayTeam, RandomGenerator random) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.random = random;
    }

    public Team getHomeTeam() { return homeTeam; }
    public Team getAwayTeam() { return awayTeam; }
    
    public int getHomeScore() { return homeScore; }
    public int getAwayScore() { return awayScore; }
    
    public int getCurrentMinute() { return currentMinute; }

    public void tick() {
        currentMinute++;
        
        // Считаем вероятность для хозяев: Атака хозяев против защиты гостей
        // Базово даем +5 к шансу, чтобы даже равные команды забивали
        int homeChance = homeTeam.getAttack() - awayTeam.getDefense() + 5;
        int awayChance = awayTeam.getAttack() - homeTeam.getDefense() + 5;

        int dice = random.nextInt(1000); 

        if (dice < homeChance) {
            homeScore++;
        } else if (dice < (homeChance + awayChance)) {
            // Если выпало число в следующем диапазоне — гол гостей
            awayScore++;
        }
    }
}