package com.example.cmessenger;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cmessenger.databinding.ActivityMainBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    FirebaseDatabase database = FirebaseDatabase.getInstance();
    String em;
    RecyclerView mesangerRecycle;
    String name_chat,name;
    ActivityMainBinding binding;
    EditText mestext;
    Button sendBut;

    ArrayList<String> messages = new ArrayList<>();
    private FirebaseAuth mAuth;

    private NotificationManager notificationManager;
    private static final int NOTYFY_ID = 1;
    private static final String CHANEL_ID = "CHANEL_ID";
    static boolean active = false;

    @Override
    public void onStart() {
        super.onStart();
        active = true;
    }

    @Override
    public void onStop() {
        super.onStop();
        active = false;
    }




    @Override
    protected void onCreate(Bundle savedInstanceState) {

        Intent i = getIntent();

        name_chat = i.getStringExtra("Name");

        mAuth = FirebaseAuth.getInstance();
        em = mAuth.getCurrentUser().getEmail().toString();

        notificationManager = (NotificationManager) getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        DocumentReference docRef = db.collection("user").document(em.toString());
        docRef.get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful()) {
                    DocumentSnapshot document = task.getResult();
                    if (document.exists()) {

                        name = document.getData().get("Nickname").toString();


                        Log.d("TAG", "DocumentSnapshot data: " + document.getData());
                    } else {
                        Log.d("TAG", "No such document");
                    }
                } else {
                    Log.d("TAG", "get failed with ", task.getException());
                }
            }
        });



        DatabaseReference myRef = database.getReference(name_chat);

        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        mestext = binding.mess;
        sendBut = binding.sendBut;
        mesangerRecycle = binding.recycle;

        int color;

        mesangerRecycle.setLayoutManager(new LinearLayoutManager(MainActivity.this));

        Data_Adapter adapt = new Data_Adapter(MainActivity.this,messages);

        mesangerRecycle.setAdapter(adapt);




        binding.button9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this,Lobby.class);
                startActivity(i);
            }
        });

        db.collection("user")
                .whereEqualTo("e-mail", em)
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                name = document.getData().get("Name").toString();
                                Log.d("TAG", document.getId() + " => " + document.getData());
                            }
                        } else {
                            Log.d("TAG", "Error getting documents: ", task.getException());
                        }
                    }
                });


        sendBut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //String msg = mestext.getText().toString();
                if(mestext.getText().toString().equals("") || mestext.getText().toString().trim().equals("")){
                    Toast.makeText(getApplicationContext(),"Введите сообщение",Toast.LENGTH_SHORT).show();
                    return;
                }
                if(mestext.getText().toString().length() > 100){
                    Toast.makeText(getApplicationContext(),"Слишком большое сообщение",Toast.LENGTH_SHORT).show();
                    return;
                }
                    //msg = name + ": " + msg;
                    myRef.push().setValue(name + ": " + mestext.getText().toString());
                    mestext.setText("");

            }
        });


        myRef.addChildEventListener(new ChildEventListener() {
            @Override
            public void onChildAdded(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {
                String msg = snapshot.getValue(String.class);

                messages.add(msg);

                adapt.notifyDataSetChanged();
                mesangerRecycle.smoothScrollToPosition(messages.size());
            }

            @Override
            public void onChildChanged(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {

            }

            @Override
            public void onChildRemoved(@NonNull DataSnapshot snapshot) {

            }

            @Override
            public void onChildMoved(@NonNull DataSnapshot snapshot, @Nullable String previousChildName) {

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });




    }

}

