package uqac.dim.gestion;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class PreposeListAdapter extends ArrayAdapter<String> {

    private Context context;
    private ArrayList<String> preposeList;

    public PreposeListAdapter(Context context, ArrayList<String> preposeList) {
        super(context, 0, preposeList);
        this.context = context;
        this.preposeList = preposeList;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Si la vue n'existe pas, la créer en utilisant le LayoutInflater
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item_prepose, parent, false);
        }

        // Récupérer le TextView et afficher le nom du préposé
        TextView preposeNameTextView = convertView.findViewById(R.id.preposeNameTextView);
        preposeNameTextView.setText(preposeList.get(position));

        return convertView;
    }
}
