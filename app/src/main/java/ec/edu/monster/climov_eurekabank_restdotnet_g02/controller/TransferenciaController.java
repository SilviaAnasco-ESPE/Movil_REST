package ec.edu.monster.climov_eurekabank_restdotnet_g02.controller;

import java.util.List;

import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.MovimientosResponse;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.TransferenciaRequest;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.service.ApiService;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TransferenciaController {
    private ApiService apiService;
    private TransferenciaCallback transferenciaCallback;

    public interface TransferenciaCallback {
        void onTransferenciaSuccess();
        void onTransferenciaFailure(String error);
    }

    public TransferenciaController(TransferenciaCallback callback) {
        this.apiService = ApiService.Builder.create();
        this.transferenciaCallback = callback;
    }

    public void transferencia(String cuentaOrigen, String cuentaDestino, Double importe) {
        if (cuentaOrigen == null || cuentaOrigen.trim().isEmpty()) {
            transferenciaCallback.onTransferenciaFailure("El número de cuenta no puede estar vacío");
            return;
        }

        if (cuentaDestino == null || cuentaDestino.trim().isEmpty()) {
            transferenciaCallback.onTransferenciaFailure("El número de cuenta no puede estar vacío");
            return;
        }

        if (importe == null || importe <= 0) {
            transferenciaCallback.onTransferenciaFailure("El valor de importe debe ser mayor a 0");
            return;
        }

        TransferenciaRequest transferenciaRequest = new TransferenciaRequest(cuentaOrigen, cuentaDestino, importe);
        Call<List<MovimientosResponse>> call = apiService.registrarTransferencia(transferenciaRequest);

        call.enqueue(new Callback<List<MovimientosResponse>>() {
            @Override
            public void onResponse(Call<List<MovimientosResponse>> call, Response<List<MovimientosResponse>> response) {
                if (response.isSuccessful()) { // Captura 200 OK
                    // La autenticación fue exitosa. El cuerpo es 'true'.
                    transferenciaCallback.onTransferenciaSuccess();
                } else { // Captura otros errores HTTP (400 Bad Request, 500 Internal, etc.)
                    transferenciaCallback.onTransferenciaFailure("Error en la transferencia: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<List<MovimientosResponse>> call, Throwable t) {
                transferenciaCallback.onTransferenciaFailure("Error de conexión: " + t.getMessage());
            }
        });
    }
}
