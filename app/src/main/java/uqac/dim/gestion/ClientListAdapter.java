package uqac.dim.gestion;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class ClientListAdapter extends ArrayAdapter<String> {

    public ClientListAdapter(Context context, ArrayList<String> clients) {
        super(context, 0, clients);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        }

        String client = getItem(position);
        TextView textView = convertView.findViewById(android.R.id.text1);
        textView.setText(client);

        return convertView;
    }
}
