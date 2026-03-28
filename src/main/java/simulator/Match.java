package simulator;

public class Match {
    
    private int currentMinute = 0;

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