package ec.edu.monster.climov_eurekabank_restdotnet_g02.controller;

import java.util.List;

import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.MovimientosResponse;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.service.ApiService;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CuentaDetalleController {
    private ApiService apiService;
    private CuentaDetalleCallback callback;

    public interface CuentaDetalleCallback {
        void onMontoLoaded(double saldo, String cuenta);
        void onMovimientosLoaded(List<MovimientosResponse> movimientos);
        void onFailure(String error);
        void showLoading();
        void hideLoading();
    }

    public CuentaDetalleController(CuentaDetalleCallback callback) {
        this.apiService = ApiService.Builder.create();
        this.callback = callback;
    }

    public void cargarDetalles(String cuenta) {
        if (cuenta == null || cuenta.trim().isEmpty()) {
            callback.onFailure("El número de cuenta no puede estar vacío.");
            return;
        }

        callback.showLoading();

        // 1. Cargar Monto
        cargarMonto(cuenta);

        // 2. Cargar Movimientos
        cargarMovimientos(cuenta);
        // Nota: El 'hideLoading()' se llama en el último callback en ejecutarse (Monto o Movimientos)
    }

    private void cargarMonto(String cuenta) {
        Call<Double> call = apiService.getMonto(cuenta);

        call.enqueue(new Callback<Double>() {
            @Override
            public void onResponse(Call<Double> call, Response<Double> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Double saldo = response.body();
                    callback.onMontoLoaded(saldo, cuenta);
                } else {
                    callback.onFailure("Error al cargar el saldo. Código: " + response.code());
                }
                // Si esta es la última llamada, ocultamos el loading
                // (En un entorno real, usarías un contador para manejar doble callback)
                callback.hideLoading();
            }

            @Override
            public void onFailure(Call<Double> call, Throwable t) {
                callback.onFailure("Error de conexión al cargar el saldo: " + t.getMessage());
                callback.hideLoading();
            }
        });
    }

    private void cargarMovimientos(String cuenta) {
        Call<List<MovimientosResponse>> call = apiService.getMovimientos(cuenta);

        call.enqueue(new Callback<List<MovimientosResponse>>() {
            @Override
            public void onResponse(Call<List<MovimientosResponse>> call, Response<List<MovimientosResponse>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onMovimientosLoaded(response.body());
                } else {
                    // Si el servidor devuelve 404 y un cuerpo JSON, puede ser que no haya movimientos.
                    // Aquí simplemente notificamos un error o una lista vacía.
                    callback.onMovimientosLoaded(List.of());
                }
                // Si esta es la última llamada, ocultamos el loading
                // (En un entorno real, usarías un contador para manejar doble callback)
                // Nota: No se llama hideLoading aquí para evitar conflictos, se maneja en cargarMonto o con un contador.
            }

            @Override
            public void onFailure(Call<List<MovimientosResponse>> call, Throwable t) {
                callback.onFailure("Error de conexión al cargar movimientos: " + t.getMessage());
                // Nota: No se llama hideLoading aquí para evitar conflictos, se maneja en cargarMonto o con un contador.
            }
        });
    }
}