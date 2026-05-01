package com.nit.service;

public interface MasterService {

    void saveData(
        String pname, String cname,
        int sy, int sm, int sd,
        int ey, int em, int ed,
        double budget, boolean completed,
        String category, double price, boolean available,
        String textPath, String imagePath
    );

    void retrieveData(Long id);
    
    void showCompleted();
    void showOngoing();
    void showAfterDate();
    void showByCategory();
    void showAvailable();
    void showTopBudget();
    void showCount();
}