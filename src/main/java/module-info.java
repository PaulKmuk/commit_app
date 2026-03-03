module com.commit.commit {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;

    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;


    opens com.commit.commit to javafx.fxml;
    exports com.commit.commit;
    exports com.commit.commit.controller;
    opens com.commit.commit.controller to javafx.fxml;

    opens com.commit.commit.dto to com.fasterxml.jackson.databind;
}