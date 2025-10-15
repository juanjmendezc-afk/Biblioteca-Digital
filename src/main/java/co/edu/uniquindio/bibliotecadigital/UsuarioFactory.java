package co.edu.uniquindio.bibliotecadigital;

public class UsuarioFactory {
    public static Usuario crearUsuario(String tipo, String id, String nombre, String telefono) {
        switch (tipo.toLowerCase()) {
            case "estudiante":
                return new UsuarioEstudiante(id, nombre, telefono);
            case "profesor":
                return new UsuarioProfesor(id, nombre, telefono);
            default:
                System.out.println("Tipo de usuario no existe: " + tipo);
                return null;
        }
    }
}