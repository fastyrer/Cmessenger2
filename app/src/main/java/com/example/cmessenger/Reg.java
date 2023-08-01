package com.example.cmessenger;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.cmessenger.databinding.ActivityRegBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

public class Reg extends AppCompatActivity {

ActivityRegBinding binding;

    private final String   TAG = "CONTACT";
    private final int PERMISSIONS_REQUEST_READ_CONTACTS = 10;

private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        mAuth = FirebaseAuth.getInstance();

        binding.button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(binding.editTextTextPersonName7.getText().toString() !=""
                        && binding.editTextTextPersonName8.getText().toString() !=""){
                    mAuth.createUserWithEmailAndPassword(binding.editTextTextPersonName7.getText().toString(),
                                    binding.editTextTextPersonName8.getText().toString())
                            .addOnCompleteListener(Reg.this, new OnCompleteListener<AuthResult>() {
                                @Override
                                public void onComplete(@NonNull Task<AuthResult> task) {
                                    if (task.isSuccessful()) {
                                        FirebaseUser user = mAuth.getCurrentUser();

                                        user.sendEmailVerification()
                                                .addOnCompleteListener(new OnCompleteListener<Void>() {
                                                    @Override
                                                    public void onComplete(@NonNull Task<Void> task) {
                                                        if (task.isSuccessful()) {

                                                                Intent i = new Intent(Reg.this,Me.class);
                                                                i.putExtra("e-mail",binding.editTextTextPersonName7.getText().toString());
                                                                startActivity(i);
                                                                Log.d("TAG", "Email sent.");

                                                        }
                                                    }
                                                });
                                        //updateUI(user);
                                    } else {
                                        // If sign in fails, display a message to the user.
                                        Log.w("TAG", "createUserWithEmail:failure", task.getException());
                                        Toast.makeText(Reg.this, "Authentication failed.",
                                                Toast.LENGTH_SHORT).show();
                                        //updateUI(null);
                                    }
                                }
                            });
                }
                    else {
                    Toast.makeText(Reg.this, "Введите почту и пароль",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });


        binding.recoverypassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Reg.this, RecoveryPas.class);
                startActivity(i);
            }
        });

        binding.button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(binding.editTextTextPersonName7.getText().toString() !="" && binding.editTextTextPersonName8.getText().toString() !="") {
                    mAuth.signInWithEmailAndPassword(binding.editTextTextPersonName7.getText().toString(), binding.editTextTextPersonName8.getText().toString())
                            .addOnCompleteListener(Reg.this, new OnCompleteListener<AuthResult>() {
                                @Override
                                public void onComplete(@NonNull Task<AuthResult> task) {
                                    if (task.isSuccessful()) {
                                        db.collection("user")
                                                .whereEqualTo("e-mail", binding.editTextTextPersonName7.getText().toString())
                                                .get()
                                                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                                                    @Override
                                                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                                                        if (task.isSuccessful()) {
                                                            for (QueryDocumentSnapshot document : task.getResult()) {
                                                                FirebaseUser user = mAuth.getCurrentUser();

                                                                Intent i = new Intent(Reg.this, Lobby.class);
                                                                startActivity(i);
                                                            }
                                                        } else {
                                                            //Log.d(TAG, "Error getting documents: ", task.getException());
                                                        }
                                                    }
                                                });


                                    } else {
                                        // If sign in fails, display a message to the user.
                                        Log.w("TAG", "signInWithEmail:failure", task.getException());
                                        Toast.makeText(Reg.this, "Authentication failed.",
                                                Toast.LENGTH_SHORT).show();
                                        //updateUI(null);
                                    }
                                }
                            });
                }
                else {
                    Toast.makeText(Reg.this, "Введите почту и пароль",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });




        if(mAuth.getCurrentUser() != null){
            Intent i = new Intent(Reg.this,Lobby.class);
            startActivity(i);
//        }


    }


}
}