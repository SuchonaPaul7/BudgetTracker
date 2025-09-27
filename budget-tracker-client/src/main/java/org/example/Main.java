package org.example;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.utils.ViewNavigator;
import org.example.views.DashboardView;
import org.example.views.LoginView;


public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Club Management");
        ViewNavigator.setMainStage(stage);
        new LoginView().show();
//        new DashboardView("luffy3@example.com").show();
    }
}


