package com.example.cmessenger;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cmessenger.databinding.ActivityMethodBinding;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class Method extends AppCompatActivity {
ActivityMethodBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMethodBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        FirebaseFirestore db = FirebaseFirestore.getInstance();

       FirebaseAuth mAuth = FirebaseAuth.getInstance();

       binding.back.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Intent i = new Intent(Method.this,Lobby.class);
               startActivity(i);
           }
       });

        binding.gener.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Method.this,Create.class);
                i.putExtra("e-mail",mAuth.getCurrentUser().getEmail().toString());
                startActivity(i);
            }
        });

        binding.personal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Method.this,PersonalCreate.class);
                startActivity(i);
            }
        });

        DocumentReference docRef1 = db.collection("user").document(mAuth.getCurrentUser().getEmail());
        docRef1.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                int inter;

                inter = Integer.parseInt(documentSnapshot.getData().get("inter").toString());

                binding.back.setTextColor(inter);
                binding.gener.setTextColor(inter);
                binding.personal.setTextColor(inter);

            }
        });


    }
}