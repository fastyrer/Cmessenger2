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

import com.example.cmessenger.databinding.ActivityProfileOtherBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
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

public class ProfileOther extends AppCompatActivity {
    TextView name,nick,age,about;
    ImageView icon;
    ActivityProfileOtherBinding binding;
    private FirebaseAuth mAuth;
    Bitmap my_image;
    String nickc,chat_name,em_other;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileOtherBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        Intent i = getIntent();
        nickc = i.getStringExtra("nick").toString();
        chat_name = i.getStringExtra("name");



        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        mAuth = FirebaseAuth.getInstance();


        name = binding.mename;
        nick = binding.menick;
        age = binding.meage;
        about = binding.meinfo;
        icon = binding.myphoto;


        db.collection("user")
                .whereEqualTo("Nickname", nickc)
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                em_other = document.getData().get("e-mail").toString();

                                try {
                                    FirebaseStorage storage = FirebaseStorage.getInstance();
                                    StorageReference ref = storage.getReference().child(em_other + "_icon.jpg");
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
                                            Toast.makeText(ProfileOther.this, "Not sucsesful", Toast.LENGTH_SHORT).show();
                                        }
                                    });
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }

                                DocumentReference docRef = db.collection("user").document(em_other);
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

                            }
                        } else {
                            Log.d("TAG","here error");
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

                binding.back.setTextColor(inter);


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



        binding.back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(ProfileOther.this,Participants.class);
                i.putExtra("name",chat_name);
                startActivity(i);
            }
        });

    }
}