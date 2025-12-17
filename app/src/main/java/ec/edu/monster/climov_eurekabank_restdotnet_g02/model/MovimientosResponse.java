package ec.edu.monster.climov_eurekabank_restdotnet_g02.model;

public class MovimientosResponse {

    // Los nombres de los atributos deben coincidir EXACTAMENTE con las claves JSON.
    // Si la clave JSON es diferente del nombre Java (opcional, pero útil para claridad)
    private int numeroMovimiento;
    private String cuentaCodigo;
    // Gson es muy bueno manejando fechas en formato ISO 8601 (el que usas: yyyy-MM-dd'T'HH:mm:ss)
    private String fecha;
    private String empleadoCodigo;
    // Tipo de movimiento (Ej: Ahorro, Retiro, Deposito, etc.)
    private String tipoCodigo;
    private double importe;
    private String cuentaReferencia;

    public MovimientosResponse() {
    }

    public MovimientosResponse(int numeroMovimiento, String cuentaCodigo, String fecha, String empleadoCodigo, String tipoCodigo, double importe, String cuentaReferencia) {
        this.numeroMovimiento = numeroMovimiento;
        this.cuentaCodigo = cuentaCodigo;
        this.fecha = fecha;
        this.empleadoCodigo = empleadoCodigo;
        this.tipoCodigo = tipoCodigo;
        this.importe = importe;
        this.cuentaReferencia = cuentaReferencia;
    }

    public int getNumeroMovimiento() {
        return numeroMovimiento;
    }

    public void setNumeroMovimiento(int numeroMovimiento) {
        this.numeroMovimiento = numeroMovimiento;
    }

    public String getCuentaCodigo() {
        return cuentaCodigo;
    }

    public void setCuentaCodigo(String cuentaCodigo) {
        this.cuentaCodigo = cuentaCodigo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEmpleadoCodigo() {
        return empleadoCodigo;
    }

    public void setEmpleadoCodigo(String empleadoCodigo) {
        this.empleadoCodigo = empleadoCodigo;
    }

    public String getTipoCodigo() {
        return tipoCodigo;
    }

    public void setTipoCodigo(String tipoCodigo) {
        this.tipoCodigo = tipoCodigo;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public String getCuentaReferencia() {
        return cuentaReferencia;
    }

    public void setCuentaReferencia(String cuentaReferencia) {
        this.cuentaReferencia = cuentaReferencia;
    }
}
