package uqac.dim.gestion;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.ArrayList;

public class BusinessClientBoardActivity extends AppCompatActivity {

    private ListView clientListView;
    private ArrayList<String> clientList = new ArrayList<>();
    private FirebaseAuth mAuth;
    private FirebaseUser currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_business_client_board);

        clientListView = findViewById(R.id.clientListView);
        Button changePasswordButton = findViewById(R.id.changePasswordButton);
        Button deleteAccountButton = findViewById(R.id.deleteAccountButton);

        // Initialisation de FirebaseAuth
        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();

        // Ajouter des clients fictifs pour tester
        clientList.add("Client 1 : Epicerie IGA");
        clientList.add("Client 2 : Restaurant Mcdonal's");
        clientList.add("Client 3 : Magasin Vêtement Equipeur");

        // Mettre à jour la liste
        ClientListAdapter adapter = new ClientListAdapter(this, clientList);
        clientListView.setAdapter(adapter);

        // Gérer l'action du bouton "Changer le mot de passe"
        changePasswordButton.setOnClickListener(v -> {
            showChangePasswordDialog();
        });

        // Gérer l'action du bouton "Supprimer le compte"
        deleteAccountButton.setOnClickListener(v -> {
            deleteAccount();
        });
    }

    // Méthode pour afficher un dialogue de changement de mot de passe
    private void showChangePasswordDialog() {
        // Créer un dialogue avec deux champs pour le mot de passe
        final EditText oldPasswordEditText = new EditText(this);
        oldPasswordEditText.setHint("Ancien mot de passe");
        final EditText newPasswordEditText = new EditText(this);
        newPasswordEditText.setHint("Nouveau mot de passe");

        // Créer le layout du dialogue
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Changer le mot de passe")
                .setMessage("Entrez votre ancien et nouveau mot de passe")
                .setView(oldPasswordEditText)
                .setView(newPasswordEditText)
                .setPositiveButton("Valider", (dialog, which) -> {
                    String oldPassword = oldPasswordEditText.getText().toString().trim();
                    String newPassword = newPasswordEditText.getText().toString().trim();

                    // Vérifier que les champs ne sont pas vides
                    if (TextUtils.isEmpty(oldPassword) || TextUtils.isEmpty(newPassword)) {
                        Toast.makeText(BusinessClientBoardActivity.this, "Veuillez remplir les deux champs", Toast.LENGTH_SHORT).show();
                    } else {
                        // Vérifier si l'ancien mot de passe est correct et procéder à la mise à jour du mot de passe
                        updatePassword(oldPassword, newPassword);
                    }
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    // Méthode pour mettre à jour le mot de passe de l'utilisateur
    private void updatePassword(String oldPassword, String newPassword) {
        if (currentUser != null) {
            currentUser.reauthenticate(EmailAuthProvider.getCredential(currentUser.getEmail(), oldPassword))
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            // Si l'ancien mot de passe est correct, mettre à jour le mot de passe
                            currentUser.updatePassword(newPassword)
                                    .addOnCompleteListener(updateTask -> {
                                        if (updateTask.isSuccessful()) {
                                            Toast.makeText(BusinessClientBoardActivity.this, "Mot de passe mis à jour", Toast.LENGTH_SHORT).show();
                                        } else {
                                            Toast.makeText(BusinessClientBoardActivity.this, "Erreur lors de la mise à jour du mot de passe", Toast.LENGTH_SHORT).show();
                                        }
                                    });
                        } else {
                            Toast.makeText(BusinessClientBoardActivity.this, "Ancien mot de passe incorrect", Toast.LENGTH_SHORT).show();
                        }
                    });
        }
    }

    // Méthode pour supprimer le compte de l'utilisateur
    private void deleteAccount() {
        if (currentUser != null) {
            currentUser.delete()
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(BusinessClientBoardActivity.this, "Compte supprimé avec succès", Toast.LENGTH_SHORT).show();
                            // Après la suppression, rediriger vers la page de connexion
                            mAuth.signOut();
                            // Vous pouvez utiliser un Intent pour rediriger l'utilisateur vers la page de connexion, par exemple :
                            // startActivity(new Intent(BusinessClientBoardActivity.this, LoginActivity.class));
                            finish();
                        } else {
                            Toast.makeText(BusinessClientBoardActivity.this, "Erreur lors de la suppression du compte", Toast.LENGTH_SHORT).show();
                        }
                    });
        } else {
            Toast.makeText(BusinessClientBoardActivity.this, "Aucun utilisateur connecté", Toast.LENGTH_SHORT).show();
        }
    }
}
