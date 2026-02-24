package app;

import db.ProjectDAO;
import scheduler.Scheduler;
import model.Project;
import java.util.*;

public class MainApp {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== PROJECT SCHEDULER MENU =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. View Scheduled Days");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter deadline (1–5): ");
                    int deadline = sc.nextInt();

                    System.out.print("Enter revenue: ");
                    double revenue = sc.nextDouble();

                    ProjectDAO.addTask(title, deadline, revenue);
                    break;

                case 2:
                    List<Project> projects = ProjectDAO.fetchProjects();
                    System.out.println("\n--- All Tasks ---");
                    for (Project p : projects) {
                        System.out.println(
                                "ID: " + p.getId() +
                                        " | " + p.getTitle() +
                                        " | Deadline: " + p.getDeadline() +
                                        " | Revenue: " + p.getRevenue()
                        );
                    }
                    break;

                case 3:
                    System.out.print("Enter project ID to delete: ");
                    int id = sc.nextInt();
                    ProjectDAO.deleteTask(id);
                    break;

                case 4:
                    List<Project> list = ProjectDAO.fetchProjects();
                    Map<String, Project> schedule =
                            Scheduler.scheduleWithDays(list);

                    System.out.println("\n--- Weekly Schedule ---");
                    double total = 0;
                    for (Map.Entry<String, Project> e : schedule.entrySet()) {
                        System.out.println(
                                e.getKey() + " : " +
                                        e.getValue().getTitle() +
                                        " (₹" + e.getValue().getRevenue() + ")"
                        );
                        total += e.getValue().getRevenue();
                    }
                    System.out.println("Total Weekly Revenue = ₹" + total);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}