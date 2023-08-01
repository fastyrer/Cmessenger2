package com.example.cmessenger;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Data_Adapter_Chat extends RecyclerView.Adapter<ViewHolder_Chat> {

    int color;

    ArrayList<String> chats;
    LayoutInflater inflater;
    Intent i;
    Context lay;

    Lobby lob;

    boolean del = false,delv = false;

    public String em;

    public Data_Adapter_Chat(Context context, ArrayList<String> chats, String em, Intent i, Lobby lob,int color) {
        this.chats = chats;
        this.inflater = LayoutInflater.from(context);
        this.em = em;
        this.lay = context;
        this.i = i;
        this.lob = lob;
        this.color = color;
    }

    @NonNull
    @Override
    public ViewHolder_Chat onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.item_chat,parent,false);
        return new ViewHolder_Chat(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder_Chat holder, int position) {
        String chat = chats.get(position);
        holder.mess.setText(chat);
        holder.em = this.em;
        holder.lay = this.lay;
        holder.i = this.i;
        this.delv = holder.del;
        holder.del = this.del;
        holder.lob = this.lob;
        holder.mess.setTextColor(color);
    }

    public boolean getdel(){
        return this.del;
    }

    public void setDel(boolean del){
        this.del = del;
    }

    @Override
    public int getItemCount() {
        return chats.size();
    }

}
