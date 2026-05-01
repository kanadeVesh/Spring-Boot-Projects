package com.nit.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.MasterRecord;
import com.nit.repo.MasterRepository;

@Service
public class MasterServiceImpl implements MasterService {

    @Autowired
    private MasterRepository repo;

    // SAVE DATA
    public void saveData(
            String pname, String cname,
            int sy, int sm, int sd,
            int ey, int em, int ed,
            double budget, boolean completed,
            String category, double price, boolean available,
            String textPath, String imagePath
    ) {
        try {
            // Read files from given path
            String text = new String(Files.readAllBytes(Paths.get(textPath)));
            byte[] image = Files.readAllBytes(Paths.get(imagePath));

            MasterRecord m = new MasterRecord();

            // Project
            m.setProjectName(pname);
            m.setClientName(cname);
            m.setStartDate(LocalDate.of(sy, sm, sd));
            m.setEndDate(LocalDate.of(ey, em, ed));
            m.setBudget(budget);
            m.setCompleted(completed);

            // Product
            m.setCategory(category);
            m.setPrice(price);
            m.setAvailable(available);

            // LOB
            m.setFileText(text);
            m.setFileImage(image);

            repo.save(m);

            System.out.println("✅ Data Saved Successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // RETRIEVE DATA → SAVE IN WORKING DIRECTORY
   public void retrieveData(Long id) {
    try {
        MasterRecord m = repo.findById(id).orElseThrow();

        // Auto file names based on ID
        String textFileName = "output_" + id + ".txt";
        String imageFileName = "output_" + id + ".jpg";

        Path textPath = Paths.get(textFileName);
        Path imagePath = Paths.get(imageFileName);

        // Write files
        Files.write(textPath, m.getFileText().getBytes());
        Files.write(imagePath, m.getFileImage());

        System.out.println("Retrieved Successfully!");
        System.out.println("Text File: " + textPath.toAbsolutePath());
        System.out.println("Image File: " + imagePath.toAbsolutePath());

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}

    // FINDER METHODS
    public void showCompleted() {
        repo.findByCompletedTrue().forEach(System.out::println);
    }

    public void showOngoing() {
        repo.findByCompletedFalse().forEach(System.out::println);
    }

    public void showAfterDate() {
        repo.findByStartDateAfter(LocalDate.of(2024,1,1))
                .forEach(System.out::println);
    }

    public void showTopBudget() {
        repo.findTop3ByOrderByBudgetDesc()
                .forEach(System.out::println);
    }

    // @QUERY METHODS
    public void showByCategory() {
        repo.getByCategory("Electronics")
                .forEach(System.out::println);
    }

    public void showAvailable() {
        repo.getAvailable()
                .forEach(System.out::println);
    }

    public void showCount() {
        System.out.println("Available Count: " + repo.getAvailableCount());
    }
}