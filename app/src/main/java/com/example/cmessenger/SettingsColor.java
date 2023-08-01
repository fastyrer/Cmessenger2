package com.example.cmessenger;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.cmessenger.databinding.ActivitySettingsColorBinding;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import yuku.ambilwarna.AmbilWarnaDialog;

public class SettingsColor extends AppCompatActivity {



    Drawable backbok,backmes,backinter;

    ActivitySettingsColorBinding binding;

    int bok,inter,mes;
    private FirebaseAuth mAuth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySettingsColorBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);




        FirebaseFirestore db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();


        DocumentReference docRef = db.collection("user").document(mAuth.getCurrentUser().getEmail());
        docRef.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {

                bok = Integer.parseInt(documentSnapshot.getData().get("bok").toString());
                inter = Integer.parseInt(documentSnapshot.getData().get("inter").toString());
                mes = Integer.parseInt(documentSnapshot.getData().get("mes").toString());
                binding.colorbok.setBackgroundColor(bok);
                binding.colormessage.setBackgroundColor(mes);
                binding.colorinterface.setBackgroundColor(inter);

            }
        });


        binding.btnchat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openColorPicker(mes,1);
            }
        });

        binding.btnmenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openColorPicker(bok,2);
            }
        });
        binding.btninter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openColorPicker(inter,3);
            }
        });


        binding.save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DocumentReference pol = db.collection("user").document(mAuth.getCurrentUser().getEmail());

                backbok = binding.colorbok.getBackground();
                backinter = binding.colorinterface.getBackground();
                backmes = binding.colormessage.getBackground();
                pol.update("mes", ((ColorDrawable) backmes).getColor())
                        .addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void aVoid) {
                                pol.update("inter", ((ColorDrawable) backinter).getColor())
                                        .addOnSuccessListener(new OnSuccessListener<Void>() {
                                            @Override
                                            public void onSuccess(Void aVoid) {
                                                pol.update("bok", ((ColorDrawable) backbok).getColor())
                                                        .addOnSuccessListener(new OnSuccessListener<Void>() {
                                                            @Override
                                                            public void onSuccess(Void aVoid) {



                                                                    Intent i = new Intent(SettingsColor.this,Lobby.class);
                                                                    startActivity(i);

                                                            }
                                                        })
                                                        .addOnFailureListener(new OnFailureListener() {
                                                            @Override
                                                            public void onFailure(@NonNull Exception e) {
                                                            }
                                                        });

                                            }
                                        })
                                        .addOnFailureListener(new OnFailureListener() {
                                            @Override
                                            public void onFailure(@NonNull Exception e) {
                                            }
                                        });

                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                            }
                        });
            }
        });

    }

    public void openColorPicker(int color,int k){
        AmbilWarnaDialog ambilWarnaDialog = new AmbilWarnaDialog(this, color, new AmbilWarnaDialog.OnAmbilWarnaListener() {
            @Override
            public void onCancel(AmbilWarnaDialog dialog) {

            }

            @Override
            public void onOk(AmbilWarnaDialog dialog, int color) {
                switch (k){
                    case 1:
                        binding.colormessage.setBackgroundColor(color);

                        break;
                    case 2:
                        binding.colorbok.setBackgroundColor(color);

                        break;
                    case 3:
                        binding.colorinterface.setBackgroundColor(color);

                        break;
                }

            }
        });
        ambilWarnaDialog.show();
    }
}