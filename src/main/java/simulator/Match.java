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
        int dice = random.nextInt(100);

        if (dice == 0) {
            homeScore++;
        } else if (dice == 1) {
            awayScore++;
        }
        // Во всех остальных случаях (2-99) голов нет
    }
}