package com.example.cmessenger;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Data_Adpter_Par extends RecyclerView.Adapter<ViewHolder_Par> {



    ArrayList<String> names;
    LayoutInflater inflater;

    ArrayList<Bitmap> bit;

    public Data_Adpter_Par(ArrayList<String> names, Context inflater) {
        this.names = names;
        this.inflater = LayoutInflater.from(inflater);

    }

    @NonNull
    @Override
    public ViewHolder_Par onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.item_info,parent,false);
        return new ViewHolder_Par(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder_Par holder, int position) {
        holder.textname.setText(names.get(position));

        //holder.icon.setImageBitmap(chel.get(position).icon);

    }

    @Override
    public int getItemCount() {
        return names.size();
    }
}
