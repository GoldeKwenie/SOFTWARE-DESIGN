module com.mycompany.demosampleproj {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.demosampleproj to javafx.fxml;
    exports com.mycompany.demosampleproj;
}
