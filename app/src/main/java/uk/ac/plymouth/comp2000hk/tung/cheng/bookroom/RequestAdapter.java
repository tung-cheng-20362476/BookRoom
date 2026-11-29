package uk.ac.plymouth.comp2000hk.tung.cheng.bookroom;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import android.widget.Toast;

public class RequestAdapter extends BaseAdapter {
    private Context context;
    private String[] items;

    public RequestAdapter(Context context, String[] items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() {
        return items.length;
    }

    @Override
    public Object getItem(int position) {
        return items[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.request_list_item, parent, false);
            holder = new ViewHolder();
            holder.textView = convertView.findViewById(R.id.bg_listview_request);
            holder.btnCancel = convertView.findViewById(R.id.btn_cancel_request);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.textView.setText(items[position]);
        
        //CHANGE ACTION IN ASSESSMENT 2 (Cancel Request Button)
        holder.btnCancel.setOnClickListener(v ->
                Toast.makeText(context, "Cancelled", Toast.LENGTH_SHORT).show());

        return convertView;
    }

    static class ViewHolder {
        TextView textView;
        android.widget.Button btnCancel;
    }
}