package com.example.cmessenger;

import android.content.Context;
import android.content.Intent;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;

public class ViewHolder_Chat extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {

    TextView mess;
    String em;
    Intent i;
    Context lay;

    Lobby lob;

    boolean del = false;

    public ViewHolder_Chat(@NonNull View itemView) {
        super(itemView);
        mess =  itemView.findViewById(R.id.textView4);

        itemView.setOnCreateContextMenuListener(this);

    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        MenuItem deleter = menu.add(Menu.NONE, 1, 1, "Delete");
        MenuItem info = menu.add(Menu.NONE,2,2,"Info");
        info.setOnMenuItemClickListener(onEditMenu);
        deleter.setOnMenuItemClickListener(onEditMenu);
    }
        private final MenuItem.OnMenuItemClickListener onEditMenu = new MenuItem.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(@NonNull MenuItem item) {
                FirebaseFirestore db = FirebaseFirestore.getInstance();
                switch (item.getItemId()){

                    case 1:
                        db.collection("user").document(em).collection("chats").document(mess.getText().toString()).delete();
                        lob.restart();
                        break;
                    case 2:
                        lob.info(mess.getText().toString());
                        break;
                }


                return true;
            }
    };
}
