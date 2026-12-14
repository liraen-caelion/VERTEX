module cl.duoc.vertex {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens cl.duoc.vertex to javafx.fxml;
    exports cl.duoc.vertex;
}