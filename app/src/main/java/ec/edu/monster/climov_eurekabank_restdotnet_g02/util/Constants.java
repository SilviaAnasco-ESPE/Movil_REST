package ec.edu.monster.climov_eurekabank_restdotnet_g02.util;

public class Constants {
    // URL BASE - IMPORTANTE: Cambiar según tu configuración
    // Para emulador Android Studio: usa 10.0.2.2
    // Para dispositivo físico: usa tu IP local (ejemplo: 192.168.1.10)
    public static final String BASE_URL = "http://10.0.2.2:5249/api/Eureka/";
    // 1. Endpoints Fijos (POST)
    // Se concatenarán directamente a BASE_URL.
    public static final String LOGIN = "Autenticar";
    public static final String DEPOSITO = "Deposito";
    public static final String RETIRO = "Retiro";
    public static final String TRANSFERENCIA = "Transferencia";

    // 2. Endpoints que requieren un parámetro de ruta (GET)
    // Definimos la estructura del path aquí, para que sea fácil de usar.
    // En el cliente Android, deberás reemplazar "{cuenta}" con el valor real.

    // Corresponde a @Path("/Monto/{cuenta}")
    public static final String GET_MONTO = "Monto/{num_cuenta}";

    // Corresponde a @Path("/Movimiento/{cuenta}")
    public static final String GET_MOVIMIENTOS = "Movimiento/{num_cuenta}";
}
