package ec.edu.monster.climov_eurekabank_restdotnet_g02.model;

public class LoginRequest {
    private String nombreUsuario;
    private String contrasena;

    public LoginRequest() {
    }

    public LoginRequest(String user, String password) {
        this.nombreUsuario = user;
        this.contrasena = password;
    }

    // Getters y Setters
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
