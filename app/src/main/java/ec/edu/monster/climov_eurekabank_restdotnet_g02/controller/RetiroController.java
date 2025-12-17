package ec.edu.monster.climov_eurekabank_restdotnet_g02.controller;

import java.util.List;

import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.MovimientosResponse;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.RetiroRequest;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.service.ApiService;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RetiroController {
    private ApiService apiService;
    private RetiroCallback retiroCallback;

    public interface RetiroCallback {
        void onRetiroSuccess();
        void onRetiroFailure(String error);
    }

    public RetiroController(RetiroCallback callback) {
        this.apiService = ApiService.Builder.create();
        this.retiroCallback = callback;
    }

    public void retiro(String cuenta, Double importe) {
        if (cuenta == null || cuenta.trim().isEmpty()) {
            retiroCallback.onRetiroFailure("El número de cuenta no puede estar vacío");
            return;
        }

        if (importe == null || importe <= 0) {
            retiroCallback.onRetiroFailure("El valor de importe debe ser mayor a 0");
            return;
        }

        RetiroRequest retiroRequest = new RetiroRequest(cuenta, importe);
        Call<List<MovimientosResponse>> call = apiService.registrarRetiro(retiroRequest);

        call.enqueue(new Callback<List<MovimientosResponse>>() {
            @Override
            public void onResponse(Call<List<MovimientosResponse>> call, Response<List<MovimientosResponse>> response) {
                if (response.isSuccessful()) { // Captura 200 OK
                    // La autenticación fue exitosa. El cuerpo es 'true'.
                    retiroCallback.onRetiroSuccess();
                } else { // Captura otros errores HTTP (400 Bad Request, 500 Internal, etc.)
                    retiroCallback.onRetiroFailure("Error en el retiro: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<List<MovimientosResponse>> call, Throwable t) {
                retiroCallback.onRetiroFailure("Error de conexión: " + t.getMessage());
            }
        });
    }
}
