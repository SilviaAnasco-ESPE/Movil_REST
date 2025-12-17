package ec.edu.monster.climov_eurekabank_restdotnet_g02.controller;

import java.util.List;

import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.DepositoRequest;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.MovimientosResponse;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.service.ApiService;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DepositoController {
    private ApiService apiService;
    private DepositoCallback depositoCallback;

    public interface DepositoCallback {
        void onDepositoSuccess();
        void onDepositoFailure(String error);
    }

    public DepositoController(DepositoCallback callback) {
        this.apiService = ApiService.Builder.create();
        this.depositoCallback = callback;
    }

    public void deposito(String cuenta, Double importe) {
        if (cuenta == null || cuenta.trim().isEmpty()) {
            depositoCallback.onDepositoFailure("El número de cuenta no puede estar vacío");
            return;
        }

        if (importe == null || importe <= 0) {
            depositoCallback.onDepositoFailure("El valor de importe debe ser mayor a 0");
            return;
        }

        DepositoRequest depositoRequest = new DepositoRequest(cuenta, importe);
        Call<List<MovimientosResponse>> call = apiService.registrarDeposito(depositoRequest);

        call.enqueue(new Callback<List<MovimientosResponse>>() {
            @Override
            public void onResponse(Call<List<MovimientosResponse>> call, Response<List<MovimientosResponse>> response) {
                if (response.isSuccessful()) { // Captura 200 OK
                    // La autenticación fue exitosa. El cuerpo es 'true'.
                    depositoCallback.onDepositoSuccess();
                } else { // Captura otros errores HTTP (400 Bad Request, 500 Internal, etc.)
                    depositoCallback.onDepositoFailure("Error en el deposito: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<List<MovimientosResponse>> call, Throwable t) {
                depositoCallback.onDepositoFailure("Error de conexión: " + t.getMessage());
            }
        });
    }
}
