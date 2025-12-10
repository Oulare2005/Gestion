package uqac.dim.gestion;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.List;

public class UserListAdapter extends BaseAdapter {

    private Context context;
    private List<User> userList;

    public UserListAdapter(Context context, List<User> userList) {
        this.context = context;
        this.userList = userList;
    }

    @Override
    public int getCount() {
        return userList.size();
    }

    @Override
    public Object getItem(int position) {
        return userList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.list_item_user, parent, false);
        }

        User user = userList.get(position);

        TextView firstNameTextView = convertView.findViewById(R.id.firstNameTextView);
        TextView identifierTextView = convertView.findViewById(R.id.identifierTextView);
        TextView lastNameTextView = convertView.findViewById(R.id.lastNameTextView);
        TextView loginTextView = convertView.findViewById(R.id.loginTextView);
        TextView roleTextView = convertView.findViewById(R.id.roleTextView);
        TextView userIdTextView = convertView.findViewById(R.id.userIdTextView);
        Button changePasswordButton = convertView.findViewById(R.id.changePasswordButton);

        firstNameTextView.setText("First Name: " + user.getFirstName());
        identifierTextView.setText("Identifier: " + user.getIdentifier());
        lastNameTextView.setText("Last Name: " + user.getLastName());
        loginTextView.setText("Login: " + user.getLogin());
        roleTextView.setText("Role: " + user.getRole());
        userIdTextView.setText("User ID: " + user.getUserId());

        // Ajouter un listener pour le bouton "Changer le mot de passe"
        changePasswordButton.setOnClickListener(v -> {
            showChangePasswordDialog(user.getLogin());
        });

        return convertView;
    }

    // Afficher un dialogue pour changer le mot de passe
    private void showChangePasswordDialog(String userEmail) {
        final EditText newPasswordEditText = new EditText(context);
        newPasswordEditText.setHint("Nouveau mot de passe");

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Changer le mot de passe")
                .setMessage("Entrer un nouveau mot de passe pour " + userEmail)
                .setView(newPasswordEditText)
                .setPositiveButton("Valider", (dialog, which) -> {
                    String newPassword = newPasswordEditText.getText().toString().trim();
                    if (newPassword.isEmpty()) {
                        Toast.makeText(context, "Le mot de passe ne peut pas être vide", Toast.LENGTH_SHORT).show();
                    } else {
                        // Appeler la méthode de mise à jour du mot de passe
                        updateUserPassword(userEmail, newPassword);
                    }
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    // Mettre à jour le mot de passe de l'utilisateur dans Firebase
    private void updateUserPassword(String userEmail, String newPassword) {
        FirebaseAuth auth = FirebaseAuth.getInstance();
        FirebaseUser currentUser = auth.getCurrentUser();

        if (currentUser != null) {
            auth.signInWithEmailAndPassword(userEmail, newPassword)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            currentUser.updatePassword(newPassword)
                                    .addOnCompleteListener(updateTask -> {
                                        if (updateTask.isSuccessful()) {
                                            Toast.makeText(context, "Mot de passe mis à jour avec succès", Toast.LENGTH_SHORT).show();
                                        } else {
                                            Toast.makeText(context, "Erreur lors de la mise à jour", Toast.LENGTH_SHORT).show();
                                        }
                                    });
                        } else {
                            Toast.makeText(context, "Erreur de connexion pour changer le mot de passe", Toast.LENGTH_SHORT).show();
                        }
                    });
        }
    }
}
