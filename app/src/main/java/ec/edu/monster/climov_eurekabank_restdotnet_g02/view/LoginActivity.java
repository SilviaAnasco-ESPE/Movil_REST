package ec.edu.monster.climov_eurekabank_restdotnet_g02.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import ec.edu.monster.climov_eurekabank_restdotnet_g02.R;
import ec.edu.monster.climov_eurekabank_restdotnet_g02.controller.LoginController;

public class LoginActivity extends AppCompatActivity implements LoginController.LoginCallback {

    private EditText etUsuario, etPassword;
    private Button btnLogin;
    private ProgressBar progressBar;
    private LoginController loginController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        loginController = new LoginController(this);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                realizarLogin();
            }
        });
    }

    private void initViews() {
        etUsuario = findViewById(R.id.et_user);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);
        progressBar = findViewById(R.id.progress_bar);
    }

    private void realizarLogin() {
        String usuario = etUsuario.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        mostrarCargando(true);
        loginController.login(usuario, password);
    }

    private void mostrarCargando(boolean mostrar) {
        progressBar.setVisibility(mostrar ? View.VISIBLE : View.GONE);
        btnLogin.setEnabled(!mostrar);
        etUsuario.setEnabled(!mostrar);
        etPassword.setEnabled(!mostrar);
    }

    @Override
    public void onLoginSuccess() {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                mostrarCargando(false);
                Toast.makeText(LoginActivity.this, "Login exitoso", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(LoginActivity.this, MenuActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    public void onLoginFailure(String error) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                mostrarCargando(false);
                Toast.makeText(LoginActivity.this, error, Toast.LENGTH_LONG).show();
            }
        });
    }
}
