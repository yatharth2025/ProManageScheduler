package scheduler;

import model.Project;

public class ScoringEngine {

    public static double calculateScore(Project p) {
        double urgencyBonus = (6 - p.getDeadline()) * 50;
        double deadlinePenalty = p.getDeadline() * 10;

        return p.getRevenue() + urgencyBonus - deadlinePenalty;
    }
}