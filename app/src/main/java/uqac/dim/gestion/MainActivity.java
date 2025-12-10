package uqac.dim.gestion;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    private EditText loginEditText, passwordEditText;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        loginEditText = findViewById(R.id.loginEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Action pour le bouton de connexion
        findViewById(R.id.loginButton).setOnClickListener(v -> loginUser());



        // Action pour le bouton d'inscription
        findViewById(R.id.registerButton).setOnClickListener(v -> {
            // Ouvrir l'écran d'inscription
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void loginUser() {
        String login = loginEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if (TextUtils.isEmpty(login) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Les deux champs sont requis !", Toast.LENGTH_SHORT).show();
            return;
        }

        // Authentifier avec l'email et le mot de passe
        mAuth.signInWithEmailAndPassword(login, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // Connexion réussie
                        String userId = mAuth.getCurrentUser().getUid();
                        db.collection("users").document(userId)
                                .get()
                                .addOnCompleteListener(task1 -> {
                                    if (task1.isSuccessful()) {
                                        DocumentSnapshot document = task1.getResult();
                                        if (document.exists()) {
                                            String role = document.getString("role");
                                            // Rediriger l'utilisateur en fonction du rôle
                                            if ("admin".equals(role)) {
                                                // Rediriger vers l'interface admin
                                                Intent adminIntent = new Intent(MainActivity.this, AdminBoardActivity.class);
                                                startActivity(adminIntent);
                                            } else if ("proposé aux clients".equals(role)) {
                                                // Rediriger vers l'interface client
                                                Intent clientIntent = new Intent(MainActivity.this, BusinessClientBoardActivity.class);
                                                startActivity(clientIntent);
                                            } else if ("proposé aux affaires résidentiels".equals(role)) {
                                                // Rediriger vers l'interface résident
                                                Intent residentialIntent = new Intent(MainActivity.this, ResidentialClientBoardActivity.class);
                                                startActivity(residentialIntent);
                                            }
                                        }
                                    }
                                });
                    } else {
                        Toast.makeText(MainActivity.this, "Échec de la connexion. Vérifiez vos informations.", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
