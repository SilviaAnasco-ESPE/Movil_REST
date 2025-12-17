package ec.edu.monster.climov_eurekabank_restdotnet_g02.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.R;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.controller.RetiroController;

public class RetiroActivity extends AppCompatActivity implements RetiroController.RetiroCallback{
    private EditText etCuenta, etImporte;
    // Renombrado: btnDeposito -> btnRetiro
    private Button btnRetiro;
    private ImageButton btnBack;
    // Renombrado: DepositoController -> RetiroController
    private RetiroController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Asume que también has renombrado el layout a activity_retiro.xml
        setContentView(R.layout.activity_retiro);

        // Renombrado
        controller = new RetiroController(this);

        initViews();
        setupListeners();
    }

    private void initViews() {
        etCuenta = findViewById(R.id.et_cuenta);
        etImporte = findViewById(R.id.et_importe);
        // Renombrado: btn_deposito -> btn_retiro (en el XML)
        btnRetiro = findViewById(R.id.btn_retiro);
        btnBack = findViewById(R.id.btn_back);
    }

    private void setupListeners() {
        // Convert button
        // Renombrado: realizarDeposito -> realizarRetiro
        btnRetiro.setOnClickListener(v -> realizarRetiro());

        // Back button (Logout)
        btnBack.setOnClickListener(v -> goToMenu());
    }

    // Renombrado: realizarDeposito -> realizarRetiro
    private void realizarRetiro() {
        String cuenta = etCuenta.getText().toString().trim();
        String importeString = etImporte.getText().toString().trim();
        Double importe = Double.parseDouble(importeString);
        // Renombrado: controller.deposito -> controller.retiro
        controller.retiro(cuenta, importe);
    }

    @Override
    // Renombrado: onDepositoSuccess -> onRetiroSuccess
    public void onRetiroSuccess() {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                // Renombrado
                Toast.makeText(RetiroActivity.this, "Retiro exitoso", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(RetiroActivity.this, MenuActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    // Renombrado: onDepositoFailure -> onRetiroFailure
    public void onRetiroFailure(String error) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(RetiroActivity.this, error, Toast.LENGTH_LONG).show();
            }
        });
    }
    private void goToMenu() {
        Intent intent = new Intent(RetiroActivity.this, MenuActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
