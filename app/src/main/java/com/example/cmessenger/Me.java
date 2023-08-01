package com.example.cmessenger;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cmessenger.databinding.ActivityMeBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class Me extends AppCompatActivity {
ActivityMeBinding binding;
String em;
private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMeBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        mAuth = FirebaseAuth.getInstance();

        em = mAuth.getCurrentUser().getEmail().toString();

        Map<String,String> dat = new HashMap<>();


        if(binding.crabout.getText().toString() != ""){
            dat.put("Info",binding.crabout.getText().toString());
        }

        binding.savedinfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseUser user = mAuth.getCurrentUser();

                Drawable backbok,backmes,backinter;
                backbok = binding.lave.getDrawable();
                backmes = binding.white.getBackground();
                backinter = binding.white.getBackground();
                StringBuilder sb = new StringBuilder(),si = new StringBuilder(),sm = new StringBuilder();

                sb.append(((ColorDrawable) backbok).getColor());
                si.append(((ColorDrawable) backinter).getColor());
                sm.append(((ColorDrawable) backmes).getColor());
                dat.put("Name",binding.crname.getText().toString());
                dat.put("Nickname",binding.crnick.getText().toString());
                dat.put("Age",binding.crage.getText().toString());
                dat.put("e-mail",mAuth.getCurrentUser().getEmail().toString());
                dat.put("bok",sb.toString());
                dat.put("inter",si.toString());
                dat.put("mes",sm.toString());
                db.collection("user").document(em).set(dat);

                Intent i = new Intent(Me.this,Lobby.class);
                startActivity(i);

            }
        });



    }
}