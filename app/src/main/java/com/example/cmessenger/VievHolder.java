package com.example.cmessenger;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class VievHolder extends RecyclerView.ViewHolder {

    TextView messages;

    public VievHolder(@NonNull View itemView) {
        super(itemView);

        messages = itemView.findViewById(R.id.mesad);
    }
}

