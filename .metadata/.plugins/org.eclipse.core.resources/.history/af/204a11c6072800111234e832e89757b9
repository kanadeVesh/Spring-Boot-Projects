package com.nit.runner;

import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.service.MasterService;

@Component
public class MasterRunner implements CommandLineRunner {

    private final MasterService service;

    public MasterRunner(MasterService service) {
        this.service = service;
    }

    public void run(String... args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Save Data (with File & Image)");
            System.out.println("2. Show Completed Projects");
            System.out.println("3. Show Ongoing Projects");
            System.out.println("4. Show Projects After Date");
            System.out.println("5. Show Products by Category");
            System.out.println("6. Show Available Products");
            System.out.println("7. Show Top 3 Budget Projects");
            System.out.println("8. Show Product Count");
            System.out.println("9. Retrieve File & Image");
            System.out.println("10. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Enter Project Name:");
                    String pname = sc.nextLine();

                    System.out.println("Enter Client Name:");
                    String cname = sc.nextLine();

                    System.out.println("Enter Start Date (yyyy mm dd):");
                    int sy = sc.nextInt(), sm = sc.nextInt(), sd = sc.nextInt();

                    System.out.println("Enter End Date (yyyy mm dd):");
                    int ey = sc.nextInt(), em = sc.nextInt(), ed = sc.nextInt();

                    System.out.println("Enter Budget:");
                    double budget = sc.nextDouble();

                    System.out.println("Completed (true/false):");
                    boolean completed = sc.nextBoolean();
                    sc.nextLine();

                    System.out.println("Enter Category:");
                    String category = sc.nextLine();

                    System.out.println("Enter Price:");
                    double price = sc.nextDouble();

                    System.out.println("Available (true/false):");
                    boolean available = sc.nextBoolean();
                    sc.nextLine();

                    System.out.println("Enter Text File Path:");
                    String textPath = sc.nextLine();

                    System.out.println("Enter Image File Path:");
                    String imagePath = sc.nextLine();

                    service.saveData(
                            pname, cname,
                            sy, sm, sd,
                            ey, em, ed,
                            budget, completed,
                            category, price, available,
                            textPath, imagePath
                    );
                    break;

                case 9:
                    System.out.println("Enter Record ID:");
                    Long id = sc.nextLong();

                    service.retrieveData(id);
                    break;

                case 2: service.showCompleted(); break;
                case 3: service.showOngoing(); break;
                case 4: service.showAfterDate(); break;
                case 5: service.showByCategory(); break;
                case 6: service.showAvailable(); break;
                case 7: service.showTopBudget(); break;
                case 8: service.showCount(); break;

                case 10:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 10);

        sc.close();
    }
}
