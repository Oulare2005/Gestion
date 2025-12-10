package uqac.dim.gestion;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class AdminBoardActivity extends AppCompatActivity {

    private ListView userListView;
    private List<User> userList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_board);

        userListView = findViewById(R.id.userListView);

        // Ajouter des utilisateurs fictifs pour tester
        userList.add(new User("Layba", "Oulare06", "Oulare", "oularelayba06@gmail.com", "Préposé aux clients", "5"));
        userList.add(new User("Mamady", "Oulare07", "Oulare", "oularelayba07@gmail.com", "Préposé aux affaires résidentiels", "6"));

        // Créer un adaptateur et l'appliquer au ListView
        UserListAdapter adapter = new UserListAdapter(this, userList);
        userListView.setAdapter(adapter);
    }
}
