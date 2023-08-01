package com.example.cmessenger;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cmessenger.databinding.ActivityParticipantsBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class Participants extends AppCompatActivity {
ActivityParticipantsBinding binding;
private FirebaseAuth mAuth;
ArrayList<Bitmap> bit;
RecyclerView recl;
String chat_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityParticipantsBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        Intent i = getIntent();

        chat_name = i.getStringExtra("name");


        recl = binding.recyclerpar;

        ArrayList<String> names = new ArrayList<>();
        ArrayList<String> email = new ArrayList<>();


        FirebaseFirestore db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();


        db.collection("user")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {


                                db.collection("user").document(document.getId()).collection("chats")
                                        .whereEqualTo("name",chat_name).get()
                                        .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                                            @Override
                                            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                                                if (task.isSuccessful()) {
                                                    for (QueryDocumentSnapshot document1 : task.getResult()) {
                                                        names.add(document.getData().get("Nickname").toString());

                                                        recl.setLayoutManager(new LinearLayoutManager(Participants.this));

                                                        Data_Adpter_Par adapt = new Data_Adpter_Par(names,Participants.this);

                                                        recl.setAdapter(adapt);

                                                        adapt.notifyDataSetChanged();
                                                        recl.smoothScrollToPosition(names.size());

                                                    }
                                                } else {

                                                }


                                            }

                                        });
                            }
                        } else {

                        }
                    }
                });


        recl.addOnItemTouchListener(new RecyclerItemClickListener(Participants.this, recl, new RecyclerItemClickListener.OnItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {

                TextView tw = view.findViewById(R.id.text_info);

                Intent i = new Intent(Participants.this,ProfileOther.class);
                i.putExtra("nick",tw.getText().toString());
                i.putExtra("name",chat_name);
                startActivity(i);
            }

            @Override
            public void onLongItemClick(View view, int position) {

            }
        }));








        binding.exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Participants.this,Lobby.class);
                startActivity(i);

            }
        });

    }


}