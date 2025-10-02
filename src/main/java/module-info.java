module org.alex.examen2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;
    requires java.naming;

    opens org.alex.examen2 to javafx.fxml;
    opens org.alex.examen2.entity to org.hibernate.orm.core;

    exports org.alex.examen2;
}