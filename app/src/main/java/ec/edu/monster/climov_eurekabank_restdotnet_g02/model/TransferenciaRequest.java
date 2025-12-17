package ec.edu.monster.climov_eurekabank_restdotnet_g02.model;

public class TransferenciaRequest {
    private String cuentaOrigen;
    private String cuentaDestino;
    private double importe;

    public TransferenciaRequest(String cuentaOrigen, String cuentaDestino, double importe) {
        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.importe = importe;
    }
}
