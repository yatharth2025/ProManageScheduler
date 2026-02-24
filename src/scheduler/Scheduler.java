package scheduler;

import model.Project;
import java.util.*;

public class Scheduler {

    public static Map<String, Project> scheduleWithDays(List<Project> projects) {

        for (Project p : projects) {
            p.setScore(ScoringEngine.calculateScore(p));
        }

        projects.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));

        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
        boolean[] used = new boolean[6];

        Map<String, Project> schedule = new LinkedHashMap<>();
        int dayIndex = 0;

        for (Project p : projects) {
            for (int d = Math.min(p.getDeadline(), 5); d >= 1; d--) {
                if (!used[d] && dayIndex < 5) {
                    used[d] = true;
                    schedule.put(days[dayIndex++], p);
                    break;
                }
            }
            if (dayIndex == 5) break;
        }
        return schedule;
    }
}