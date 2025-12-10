package uqac.dim.gestion;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class StaffManagementActivity extends AppCompatActivity {

    private ListView staffListView;
    private ArrayList<String> staffList = new ArrayList<>();
    private FirebaseFirestore db = FirebaseFirestore.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_management);

        staffListView = findViewById(R.id.staffListView);
        loadStaff();
    }

    private void loadStaff() {
        db.collection("client_staff")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        QuerySnapshot documentSnapshots = task.getResult();
                        for (QueryDocumentSnapshot document : documentSnapshots) {
                            String staffName = document.getString("name");
                            staffList.add(staffName);
                        }
                        updateStaffList();
                    } else {
                        Toast.makeText(StaffManagementActivity.this, "Error loading staff", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void updateStaffList() {
        StaffListAdapter adapter = new StaffListAdapter(this, staffList);
        staffListView.setAdapter(adapter);
    }
}
