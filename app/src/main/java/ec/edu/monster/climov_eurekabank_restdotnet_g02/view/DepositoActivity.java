package ec.edu.monster.climov_eurekabank_restdotnet_g02.view;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import ec.edu.monster.climov_eurekabank_restdotnet_g02.R;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.controller.DepositoController;

public class DepositoActivity extends AppCompatActivity implements DepositoController.DepositoCallback{
    private EditText etCuenta, etImporte;
    private Button btnDeposito;
    private ImageButton btnBack;
    private DepositoController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deposito);

        controller = new DepositoController(this);

        initViews();
        setupListeners();
    }

    private void initViews() {
        etCuenta = findViewById(R.id.et_cuenta);
        etImporte = findViewById(R.id.et_importe);
        btnDeposito = findViewById(R.id.btn_deposito);
        btnBack = findViewById(R.id.btn_back);
    }

    private void setupListeners() {
        // Convert button
        btnDeposito.setOnClickListener(v -> realizarDeposito());

        // Back button (Logout)
        btnBack.setOnClickListener(v -> goToMenu());
    }

    private void realizarDeposito() {
        String cuenta = etCuenta.getText().toString().trim();
        String importeString = etImporte.getText().toString().trim();
        Double importe = Double.parseDouble(importeString);
        controller.deposito(cuenta, importe);
    }

    @Override
    public void onDepositoSuccess() {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(DepositoActivity.this, "Deposito exitoso", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(DepositoActivity.this, MenuActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    public void onDepositoFailure(String error) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(DepositoActivity.this, error, Toast.LENGTH_LONG).show();
            }
        });
    }
    private void goToMenu() {
        Intent intent = new Intent(DepositoActivity.this, MenuActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
