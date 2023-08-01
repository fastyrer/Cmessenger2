package com.example.cmessenger;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Data_Adapter extends RecyclerView.Adapter<VievHolder> {
    //int color;
    ArrayList<String> messages;
    LayoutInflater inflater;

    public Data_Adapter(Context context, ArrayList<String> messages) {
        this.messages = messages;
        this.inflater = LayoutInflater.from(context);
        //this.color = color;
    }

    @NonNull
    @Override
    public VievHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.item_message,parent,false);
        return new VievHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VievHolder holder, int position) {
        String msg = messages.get(position);

        holder.messages.setText(msg);
        //holder.messages.setTextColor(color);

    }

    @Override
    public int getItemCount() {
        return messages.size();
    }

}
