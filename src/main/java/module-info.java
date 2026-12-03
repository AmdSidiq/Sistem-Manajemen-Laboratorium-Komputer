module com.pbo.sistemmanajemenlab {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.pbo.sistemmanajemenlab to javafx.fxml;
    opens com.pbo.sistemmanajemenlab.model to javafx.fxml;
    opens com.pbo.sistemmanajemenlab.view to javafx.fxml;
    opens com.pbo.sistemmanajemenlab.controller to javafx.fxml;

    exports com.pbo.sistemmanajemenlab;
    exports com.pbo.sistemmanajemenlab.model;
    exports com.pbo.sistemmanajemenlab.view;
    exports com.pbo.sistemmanajemenlab.controller;
}
