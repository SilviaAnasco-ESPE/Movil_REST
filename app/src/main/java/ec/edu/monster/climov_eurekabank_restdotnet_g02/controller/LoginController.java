package ec.edu.monster.climov_eurekabank_restdotnet_g02.controller;

import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.LoginRequest;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.service.ApiService;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginController {
    private ApiService apiService;
    private LoginCallback loginCallback;

    public interface LoginCallback {
        void onLoginSuccess();
        void onLoginFailure(String error);
    }

    public LoginController(LoginCallback callback) {
        this.apiService = ApiService.Builder.create();
        this.loginCallback = callback;
    }

    public void login(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            loginCallback.onLoginFailure("El usuario no puede estar vacío");
            return;
        }

        if (password == null || password.trim().isEmpty()) {
            loginCallback.onLoginFailure("La contraseña no puede estar vacía");
            return;
        }

        LoginRequest usuario = new LoginRequest(username, password);
        Call<Boolean> call = apiService.login(usuario);
        System.out.println(call);
        call.enqueue(new Callback<Boolean>() {
            @Override
            public void onResponse(Call<Boolean> call, Response<Boolean> response) {
                if (response.isSuccessful()) { // Captura 200 OK
                    // La autenticación fue exitosa. El cuerpo es 'true'.
                    loginCallback.onLoginSuccess();

                } else if (response.code() == 401) { // Captura 401 Unauthorized
                    // Credenciales incorrectas, según la lógica del servidor
                    loginCallback.onLoginFailure("Credenciales incorrectas");

                } else { // Captura otros errores HTTP (400 Bad Request, 500 Internal, etc.)
                    loginCallback.onLoginFailure("Error en la respuesta del servidor (HTTP " + response.code() + ")");
                }
            }

            @Override
            public void onFailure(Call<Boolean> call, Throwable t) {
                loginCallback.onLoginFailure("Error de conexión: " + t.getMessage());
            }
        });
    }
}