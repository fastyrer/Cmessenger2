package com.example.cmessenger;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.cmessenger.databinding.ActivityPersonalCreateBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.HashMap;
import java.util.Map;

public class PersonalCreate extends AppCompatActivity {
ActivityPersonalCreateBinding binding;

String my_em,other_em,my_nick,other_nick;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPersonalCreateBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        FirebaseFirestore db = FirebaseFirestore.getInstance();
        FirebaseAuth mauf = FirebaseAuth.getInstance();

        my_em = mauf.getCurrentUser().getEmail();


        DocumentReference docRef = db.collection("user").document(my_em);
        docRef.get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful()) {
                    DocumentSnapshot document = task.getResult();
                    if (document.exists()) {

                        my_nick = document.getData().get("Nickname").toString();

                    } else {
                        Log.d("TAG", "No such document");
                    }
                } else {
                    Log.d("TAG", "get failed with ", task.getException());
                }
            }
        });




        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it = new Intent(PersonalCreate.this,Method.class);
                startActivity(it);
            }
        });


        binding.create.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                other_nick = binding.namechela.getText().toString();

                db.collection("user")
                        .whereEqualTo("Nickname", other_nick)
                        .get()
                        .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                            @Override
                            public void onComplete(@NonNull Task<QuerySnapshot> task) {
                                if (task.isSuccessful()) {
                                    for (QueryDocumentSnapshot document : task.getResult()) {
                                        other_em = document.getId();
                                        Map<String,String> m = new HashMap<>();
                                        m.put("name", my_nick + " & " + other_nick);
                                        m.put("pass","");

                                        db.collection("user").document(my_em)
                                                .collection("chats").document(my_nick + " & " + other_nick).set(m);
                                        db.collection("user").document(other_em)
                                                .collection("chats").document(my_nick + " & " + other_nick).set(m);

                                        Intent i = new Intent(PersonalCreate.this,MainActivity.class);
                                        i.putExtra("e-mail",mauf.getCurrentUser().getEmail().toString());
                                        i.putExtra("Name",(my_nick.toString() + " & " + other_nick.toString()));
                                        startActivity(i);
                                    }
                                } else {
                                    Log.d("TAG", "Error getting documents: ", task.getException());
                                }
                            }
                        });




            }
        });


        DocumentReference docRef1 = db.collection("user").document(mauf.getCurrentUser().getEmail());
        docRef1.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                int inter,mes;

                inter = Integer.parseInt(documentSnapshot.getData().get("inter").toString());
                mes = Integer.parseInt(documentSnapshot.getData().get("mes").toString());

                binding.namechela.setTextColor(mes);

                binding.create.setTextColor(inter);


            }
        });


    }
}