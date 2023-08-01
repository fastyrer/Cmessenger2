package com.example.cmessenger;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.cmessenger.databinding.ActivityMyAccountBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FileDownloadTask;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.io.File;
import java.io.IOException;
public class MyAccount extends AppCompatActivity{
ActivityMyAccountBinding binding;
String em;
TextView name,nick,age,about;
ImageView icon;
Bitmap my_image;
private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMyAccountBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        name = binding.mename;
        nick = binding.menick;
        age = binding.meage;
        about = binding.meinfo;
        icon = binding.myphoto;


        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        mAuth = FirebaseAuth.getInstance();



        em = mAuth.getCurrentUser().getEmail().toString();




        DocumentReference docRef1 = db.collection("user").document(mAuth.getCurrentUser().getEmail());
        docRef1.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                int inter,mes;

                inter = Integer.parseInt(documentSnapshot.getData().get("inter").toString());
                mes = Integer.parseInt(documentSnapshot.getData().get("mes").toString());

                binding.back.setTextColor(inter);
                binding.change.setTextColor(inter);

                binding.name.setTextColor(mes);
                binding.mename.setTextColor(mes);
                nick.setTextColor(mes);
                age.setTextColor(mes);
                about.setTextColor(mes);

                binding.nickt.setTextColor(mes);
                binding.aget.setTextColor(mes);
                binding.aboutt.setTextColor(mes);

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
                    binding.myphoto.setImageBitmap(my_image);

                }
            }).addOnFailureListener(new OnFailureListener() {
                @Override
                public void onFailure(@NonNull Exception e) {
                    Toast.makeText(MyAccount.this, "Not sucsesful", Toast.LENGTH_SHORT).show();
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }


        DocumentReference docRef = db.collection("user").document(em.toString());
        docRef.get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful()) {
                    DocumentSnapshot document = task.getResult();
                    if (document.exists()) {

                        name.setText(document.getData().get("Name").toString());
                        age.setText(document.getData().get("Age").toString());
                        nick.setText(document.getData().get("Nickname").toString());
                        about.setText(document.getData().get("Info").toString());



                        Log.d("TAG", "DocumentSnapshot data: " + document.getData());
                    } else {
                        Log.d("TAG", "No such document");
                    }
                } else {
                    Log.d("TAG", "get failed with ", task.getException());
                }
            }
        });

        binding.change.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MyAccount.this,ChangeInfo.class);
                i.putExtra("e-mail",em);
                i.putExtra("name",name.getText());
                i.putExtra("age",age.getText());
                i.putExtra("nick",nick.getText());
                i.putExtra("info",about.getText());
                startActivity(i);
            }
        });

        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MyAccount.this,Lobby.class);
                startActivity(i);
            }
        });

        binding.delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MyAccount.this,DeleteUser.class);
                startActivity(i);
            }
        });



    }

}