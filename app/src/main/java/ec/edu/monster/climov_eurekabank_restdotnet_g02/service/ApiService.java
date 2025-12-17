package ec.edu.monster.climov_eurekabank_restdotnet_g02.service;

import java.util.List;
import java.util.concurrent.TimeUnit;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.DepositoRequest;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.LoginRequest;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.MovimientosResponse;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.RetiroRequest;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.model.TransferenciaRequest;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.util.Constants;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

/**
 * Interface para definir los endpoints de la API REST
 * Usa Retrofit para realizar las peticiones HTTP
 */
public interface ApiService {
    @POST(Constants.LOGIN)
    Call<Boolean> login(@Body LoginRequest request);
    @GET(Constants.GET_MONTO)
    Call<Double> getMonto(@Path("num_cuenta") String cuenta);

    @GET(Constants.GET_MOVIMIENTOS)
    Call<List<MovimientosResponse>> getMovimientos(@Path("num_cuenta") String cuenta);

    @POST(Constants.DEPOSITO)
    Call<List<MovimientosResponse>> registrarDeposito(@Body DepositoRequest request);

    @POST(Constants.RETIRO)
    Call<List<MovimientosResponse>> registrarRetiro(@Body RetiroRequest request);

    @POST(Constants.TRANSFERENCIA)
    Call<List<MovimientosResponse>> registrarTransferencia(@Body TransferenciaRequest request);

    // --- BUILDER (Sin cambios necesarios aquí) ---
    class Builder {
        public static ApiService create() {
            // Logging interceptor para ver las peticiones en Logcat (debug)
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BODY);

            // Cliente HTTP con timeouts y logging
            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(logging)
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .writeTimeout(30, TimeUnit.SECONDS)
                    .build();

            // Configuración de Retrofit
            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(Constants.BASE_URL)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

            return retrofit.create(ApiService.class);
        }
    }
}
