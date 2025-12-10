package uqac.dim.gestion;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class StaffListAdapter extends ArrayAdapter<String> {

    private Context context;
    private List<String> staffList;

    public StaffListAdapter(Context context, List<String> staffList) {
        super(context, R.layout.item_staff, staffList); // R.layout.item_staff est le layout pour chaque élément de la liste
        this.context = context;
        this.staffList = staffList;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.item_staff, parent, false);
        }

        // Récupérer le nom du préposé
        String staffName = staffList.get(position);

        // Remplir les données dans les éléments de la vue
        TextView staffNameTextView = convertView.findViewById(R.id.staffNameTextView);
        staffNameTextView.setText(staffName);

        return convertView;
    }
}
