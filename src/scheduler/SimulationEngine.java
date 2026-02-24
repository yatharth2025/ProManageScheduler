package scheduler;

import java.util.Random;

public class SimulationEngine {

    public static double expectedFutureValue() {
        Random r = new Random();
        double expected = 0;

        for (int i = 0; i < 1000; i++) {
            double futureRevenue = r.nextInt(5000);
            expected += futureRevenue;
        }
        return expected / 1000;
    }
}