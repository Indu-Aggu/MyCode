package org.example;

import org.example.Exports.Controller.ExpoController;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MainRunner implements ApplicationRunner {

    private final ExpoController expoController;

    public MainRunner(ExpoController expoController) {
        this.expoController = expoController;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
//        expoController.saveRecord(null);
    }
}
