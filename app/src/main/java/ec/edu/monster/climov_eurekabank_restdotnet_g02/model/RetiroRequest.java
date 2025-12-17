package ec.edu.monster.climov_eurekabank_restdotnet_g02.model;

public class RetiroRequest {
    private String numCuenta;
    private double importe;

    public RetiroRequest(String numCuenta, double importe) {
        this.numCuenta = numCuenta;
        this.importe = importe;
    }
}
