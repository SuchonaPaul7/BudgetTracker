package org.example.controllers;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import org.example.dialogs.CreateNewCategoryDialog;
import org.example.models.User;
import org.example.utils.SqlUtil;
import org.example.views.DashboardView;

public class DashboardController {

    private DashboardView dashboardView;
    private User user;


    public DashboardController(DashboardView dashboardView) {
        this.dashboardView = dashboardView;
        fetchUserData();
         intialize();
    }
    public void fetchUserData(){
        user = SqlUtil.getUserByEmail(dashboardView.getEmail());
    }
    private void intialize(){
        addMenuActions();
//        addRecentTransactionActions();
//        addComboBoxActions();
//        addViewChartAction();
//        addTableActions();
    }

    private void addMenuActions(){
        dashboardView.getCreateCategoryMenuItem().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                new CreateNewCategoryDialog(user).showAndWait();
            }
        });

    }


}
