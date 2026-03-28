package simulator;

public class Match {
    
    private Team homeTeam;
    private Team awayTeam;
    private int currentMinute = 0;

    public Match(Team homeTeam, Team awayTeam) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
    }

    public Team getHomeTeam() {
        return homeTeam;
    }

    public Team getAwayTeam() {
        return awayTeam;
    }

    public int getHomeScore() {
        return 0;
    }

    public int getAwayScore() {
        return 0;
    }

    public int getCurrentMinute() {
        return currentMinute;
    }

    public void tick() {
        //todo реализовать логику матча (атаки, голы) позднее до конца
        currentMinute++;
    }
}