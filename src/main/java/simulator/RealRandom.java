package simulator;
import java.util.Random;

public class RealRandom implements RandomGenerator {
    private Random jRandom = new Random();
    @Override
    public int nextInt(int bound) {
        return jRandom.nextInt(bound);
    }
}