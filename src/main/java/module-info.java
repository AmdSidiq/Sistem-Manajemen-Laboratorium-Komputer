module com.pbo.sistemmanajemenlab {
    requires javafx.controls;
    requires java.sql;

    exports com.pbo.sistemmanajemenlab;
    exports com.pbo.sistemmanajemenlab.model;
    exports com.pbo.sistemmanajemenlab.view;
    exports com.pbo.sistemmanajemenlab.controller;
    exports com.pbo.sistemmanajemenlab.dao;
    exports com.pbo.sistemmanajemenlab.session;
}
