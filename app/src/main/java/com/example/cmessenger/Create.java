package com.example.cmessenger;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cmessenger.databinding.ActivityCreateBinding;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class Create extends AppCompatActivity {
ActivityCreateBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCreateBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        FirebaseAuth mAuth = FirebaseAuth.getInstance();
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        binding.button5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                if(binding.editTextTextPersonName2.getText().toString() == ""){
                    Toast.makeText(Create.this,"Введите имя чата",Toast.LENGTH_SHORT).show();
                }

                else {


                    Map<String,String> dat = new HashMap<>();
                    dat.put("name",binding.editTextTextPersonName2.getText().toString());
                    dat.put("pass",binding.editTextTextPersonName3.getText().toString());
                    dat.put("e-mail",mAuth.getCurrentUser().getEmail());
                    db.collection("user").document(mAuth.getCurrentUser().getEmail())
                            .collection("chats").document(binding.editTextTextPersonName2.getText().toString()).set(dat);


                    Intent i = new Intent(Create.this,MainActivity.class);
                    i.putExtra("e-mail",mAuth.getCurrentUser().getEmail());
                    i.putExtra("Name",binding.editTextTextPersonName2.getText().toString());
                    startActivity(i);


                }
            }
        });

        binding.button6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(binding.editTextTextPersonName2.getText().toString() == ""){
                    Toast.makeText(Create.this,"Введите имя чата",Toast.LENGTH_SHORT).show();
                }
                else {

                    Intent i = new Intent(Create.this,MainActivity.class);
                    i.putExtra("e-mail",mAuth.getCurrentUser().getEmail());
                    i.putExtra("Name",binding.editTextTextPersonName2.getText().toString());
                    startActivity(i);

                }
            }
        });

        DocumentReference docRef1 = db.collection("user").document(mAuth.getCurrentUser().getEmail());
        docRef1.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                int inter,mes;

                inter = Integer.parseInt(documentSnapshot.getData().get("inter").toString());
                mes = Integer.parseInt(documentSnapshot.getData().get("mes").toString());

                binding.textView2.setTextColor(mes);
                binding.editTextTextPersonName2.setTextColor(mes);

                binding.textView3.setTextColor(mes);
                binding.editTextTextPersonName3.setTextColor(mes);

                binding.button5.setTextColor(inter);
                binding.button6.setTextColor(inter);

            }
        });

    }
}