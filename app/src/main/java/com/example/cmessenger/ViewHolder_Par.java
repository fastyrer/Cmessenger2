package com.example.cmessenger;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ViewHolder_Par extends RecyclerView.ViewHolder {

    TextView textname;
    ImageView icon;

    public ViewHolder_Par(@NonNull View itemView) {
        super(itemView);

        textname = itemView.findViewById(R.id.text_info);
        icon = itemView.findViewById(R.id.photo_info);

    }
}
