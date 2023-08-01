package com.example.cmessenger;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cmessenger.databinding.ActivityLobbyBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.storage.FileDownloadTask;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class Lobby extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener{
ActivityLobbyBinding binding;
Bitmap my_image;
private DrawerLayout drawerLayout;
private FirebaseAuth mAuth;
public String em;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLobbyBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);


        Toolbar toolbar = findViewById(R.id.toolbar_lob);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawner_layoutLobby);
        NavigationView navigationView = findViewById(R.id.nav_view_lob);
        navigationView.setNavigationItemSelectedListener(Lobby.this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout,toolbar,
                R.string.open_nav,R.string.close_nav);

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        View headerview = navigationView.getHeaderView(0);
        TextView namet = headerview.findViewById(R.id.name);
        TextView emilt = headerview.findViewById(R.id.email);



        ImageView image = headerview.findViewById(R.id.myphoto);

        mAuth = FirebaseAuth.getInstance();

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        RecyclerView recl = binding.chatsRecycler;

        Intent i = getIntent();

        Intent l = getIntent();

        em = mAuth.getCurrentUser().getEmail().toString();

        ArrayList<String> chats = new ArrayList<>();

        emilt.setText(em);


        DocumentReference docRef = db.collection("user").document(mAuth.getCurrentUser().getEmail());
        docRef.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                int bok;
                bok = Integer.parseInt(documentSnapshot.getData().get("bok").toString());

                binding.navViewLob.setItemTextColor(ColorStateList.valueOf(bok));
                binding.navViewLob.setItemIconTintList(ColorStateList.valueOf(bok));

                namet.setTextColor(bok);
                emilt.setTextColor(bok);


            }
        });


        try {
            FirebaseStorage storage = FirebaseStorage.getInstance();
            StorageReference ref = storage.getReference().child(mAuth.getCurrentUser().getEmail() + "_icon.jpg");
            final File localFile = File.createTempFile("Images", "bmp");
            ref.getFile(localFile).addOnSuccessListener(new OnSuccessListener< FileDownloadTask.TaskSnapshot >() {
                @Override
                public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                    my_image = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                    image.setImageBitmap(my_image);

                }
            }).addOnFailureListener(new OnFailureListener() {
                @Override
                public void onFailure(@NonNull Exception e) {
                    Toast.makeText(Lobby.this, "Not sucsesful", Toast.LENGTH_SHORT).show();
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }

        DocumentReference docRef1 = db.collection("user").document(em);
        docRef1.get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful()) {
                    DocumentSnapshot document = task.getResult();
                    if (document.exists()) {

                        namet.setText(document.getData().get("Nickname").toString());

                        Log.d("TAG", "DocumentSnapshot data: " + document.getData());
                    } else {
                        Log.d("TAG", "No such document");
                    }
                } else {
                    Log.d("TAG", "get failed with ", task.getException());
                }
            }
        });


        db.collection("user").document(em)
                .collection("chats").get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {

                                DocumentReference docRef1 = db.collection("user").document(mAuth.getCurrentUser().getEmail());
                                docRef1.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
                                    @Override
                                    public void onSuccess(DocumentSnapshot documentSnapshot) {
                                        int mes;


                                        mes = Integer.parseInt(documentSnapshot.getData().get("mes").toString());

                                        chats.add(document.getId().toString());
                                        recl.setLayoutManager(new LinearLayoutManager(Lobby.this));
                                        Data_Adapter_Chat adapt = new Data_Adapter_Chat(Lobby.this,chats,em,l,Lobby.this,mes);
                                        recl.setAdapter(adapt);

                                        adapt.notifyDataSetChanged();
                                        recl.smoothScrollToPosition(chats.size());


                                    }
                                });



                            }

                        } else {
                            Log.d("TAG", "Error getting documents: ", task.getException());
                        }
                    }
                });

        binding.button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it = getIntent();

                Intent i = new Intent(Lobby.this,Method.class);
                i.putExtra("e-mail",em);
                startActivity(i);
            }
        });

        recl.addOnItemTouchListener(new RecyclerItemClickListener(Lobby.this, recl, new RecyclerItemClickListener.OnItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {
                TextView tw = view.findViewById(R.id.textView4);
                Intent i = new Intent(Lobby.this, MainActivity.class);
                i.putExtra("Name",tw.getText().toString());
                i.putExtra("e-mail",em);
                startActivity(i);
            }

            @Override
            public void onLongItemClick(View view, int position) {
//                db.collection("user").document(em)
//                        .collection("chats").get()
//                        .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
//                            @Override
//                            public void onComplete(@NonNull Task<QuerySnapshot> task) {
//                                if (task.isSuccessful()) {
//                                    for (QueryDocumentSnapshot document : task.getResult()) {
//                                        chats.add(document.getId().toString());
//                                        Data_Adapter_Chat adapt = new Data_Adapter_Chat(Lobby.this,chats,em,l,Lobby.this);
//
//
//                                        Log.d("TAG", document.getId() + " => " + document.getData().get("name"));
//
//                                        if (adapt.getdel() == false){
//                                            adapt.setDel(false);
//                                            Intent i = new Intent(Lobby.this,Lobby.class);
//                                            startActivity(i);
//                                        }
//
//
//                                    }
//
//                                } else {
//                                    Log.d("TAG", "Error getting documents: ", task.getException());
//                                }
//                            }
//                        });
            }

        }));



    }



    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()){
            case R.id.nav_home:
                Toast.makeText(this, "You already at home", Toast.LENGTH_SHORT).show();
                break;
            case R.id.nav_me:
                Intent i = new Intent(Lobby.this,MyAccount.class);
                startActivity(i);
                break;
            case R.id.nav_about:
                String url = "https://vk.com/id589350501";
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
                break;
            case R.id.nav_share:
                Intent t = new Intent(Lobby.this,ABOUT.class);
                startActivity(t);
                break;
            case R.id.nav_logout:
                Toast.makeText(this, "Logout", Toast.LENGTH_SHORT).show();
                mAuth.signOut();
                Intent g = new Intent(Lobby.this, Reg.class);
                startActivity(g);
                break;
            case R.id.settings:
                Intent s = new Intent(Lobby.this,SettingsColor.class);
                startActivity(s);
        }
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;

    }

    @Override
    public void onBackPressed(){
        if(drawerLayout.isDrawerOpen(GravityCompat.START)){
            drawerLayout.closeDrawer(GravityCompat.START);
        }

        else{
            super.onBackPressed();
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }

    public void restart(){
        Intent i = new Intent(Lobby.this,Lobby.class);
        startActivity(i);
    }

    public void info(String name){
        Intent i = new Intent(Lobby.this,Participants.class);
        i.putExtra("name",name);
        startActivity(i);
    }

}