module co.edu.uniquindio.bibliotecadigital {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.uniquindio.bibliotecadigital to javafx.fxml;
    exports co.edu.uniquindio.bibliotecadigital;
}