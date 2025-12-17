package ec.edu.monster.climov_eurekabank_restdotnet_g02.view;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.R;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.controller.TransferenciaController;

public class TransferenciaActivity extends AppCompatActivity implements TransferenciaController.TransferenciaCallback {
    // Nuevas vistas para la cuenta de origen y destino
    private EditText etCuentaOrigen, etCuentaDestino, etImporte;
    private Button btnTransferencia;
    private ImageButton btnBack;
    private TransferenciaController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Asume que tienes un layout llamado activity_transferencia.xml
        setContentView(R.layout.activity_transferencia);

        controller = new TransferenciaController(this);

        initViews();
        setupListeners();
    }

    private void initViews() {
        // Mapeo de las nuevas vistas
        etCuentaOrigen = findViewById(R.id.et_cuenta_origen);
        etCuentaDestino = findViewById(R.id.et_cuenta_destino);
        etImporte = findViewById(R.id.et_importe);
        btnTransferencia = findViewById(R.id.btn_transferencia);
        btnBack = findViewById(R.id.btn_back);
    }

    private void setupListeners() {
        // Botón de transferencia
        btnTransferencia.setOnClickListener(v -> realizarTransferencia());

        // Botón Volver
        btnBack.setOnClickListener(v -> goToMenu());
    }

    private void realizarTransferencia() {
        String cuentaOrigen = etCuentaOrigen.getText().toString().trim();
        String cuentaDestino = etCuentaDestino.getText().toString().trim();
        String importeString = etImporte.getText().toString().trim();

        if (importeString.isEmpty()) {
            Toast.makeText(this, "Debe ingresar un importe.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            Double importe = Double.parseDouble(importeString);
            // Llama al método del controlador
            controller.transferencia(cuentaOrigen, cuentaDestino, importe);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "El importe debe ser un número válido.", Toast.LENGTH_SHORT).show();
            Log.e("TransferenciaActivity", "Error de formato de número: " + e.getMessage());
        }
    }

    @Override
    public void onTransferenciaSuccess() {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(TransferenciaActivity.this, "Transferencia realizada con éxito", Toast.LENGTH_LONG).show();

                // Regresar al menú principal después del éxito
                Intent intent = new Intent(TransferenciaActivity.this, MenuActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    public void onTransferenciaFailure(String error) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(TransferenciaActivity.this, "Fallo: " + error, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void goToMenu() {
        Intent intent = new Intent(TransferenciaActivity.this, MenuActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}