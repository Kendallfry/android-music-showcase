// used this activity from the previous project as well
// FourthActivity functions as a Custom ArrayAdapter for ThirdActivity's ListView.
package com.example.finalproject;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class FourthActivity extends ArrayAdapter<String> {
    private final Activity context;

    private final String[] name;
    private final String[] nickname;

    private final Integer[] imgid;
    public FourthActivity(@NonNull Activity context, String [] name, String[] nickname, Integer[] imgid) {
        super(context, R.layout.fourth_activity, name);
        this.context=context;
        this.name=name;
        this.nickname=nickname;
        this.imgid=imgid;

    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // return super.getView(position, convertView, parent);
        LayoutInflater inflater = context.getLayoutInflater();
        View rowView=inflater.inflate(R.layout.fourth_activity, null, true);

        TextView textname=rowView.findViewById(R.id.name);
        TextView textnickname=rowView.findViewById(R.id.nickname);
        ImageView imgfavorite=rowView.findViewById(R.id.icon);

        textname.setText(name[position]);
        textnickname.setText(nickname[position]);
        imgfavorite.setImageResource(imgid[position]);



        return rowView;
    }


}
