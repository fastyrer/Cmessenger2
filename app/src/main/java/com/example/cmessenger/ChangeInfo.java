package com.example.cmessenger;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.cmessenger.databinding.ActivityChangeInfoBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;





public class ChangeInfo extends AppCompatActivity {
    ActivityChangeInfoBinding binding;
    String em;
    EditText name,nickname,age,info;
    private FirebaseAuth mAuth;

    private static final int SELECT_PICTURE = 1;

    private String selectedImagePath;
    //ADDED
    private String filemanagerstring;



    public ImageView pick;
    public static final int CAMERA_REQUEST = 100;
    public static final int STORAGE_REQUEST = 101;
    String cameraPermission[];
    String storagePermission[];


    Uri imageUri;

    private static final int PICK_IMAGE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityChangeInfoBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        FirebaseStorage storage = FirebaseStorage.getInstance();
        StorageReference storageRef = storage.getReference();

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        name = binding.namech;
        nickname = binding.nicknamech;
        age = binding.agech;
        info = binding.infich;




        Intent it = getIntent();
        em = it.getStringExtra("e-mail").toString();


        StorageReference iconsRef = storageRef.child(em + "_icon.jpg");


        DocumentReference docRef = db.collection("user").document(em.toString());
        docRef.get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                if (task.isSuccessful()) {
                    DocumentSnapshot document = task.getResult();
                    if (document.exists()) {

                        name.setText(document.getData().get("Name").toString());
                        age.setText(document.getData().get("Age").toString());
                        nickname.setText(document.getData().get("Nickname").toString());
                        info.setText(document.getData().get("Info").toString());


                        Log.d("TAG", "DocumentSnapshot data: " + document.getData());
                    } else {
                        Log.d("TAG", "No such document");
                    }
                } else {
                    Log.d("TAG", "get failed with ", task.getException());
                }
            }
        });



        DocumentReference docRef1 = db.collection("user").document(em);
        docRef1.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                int inter,mes;

                inter = Integer.parseInt(documentSnapshot.getData().get("inter").toString());
                mes = Integer.parseInt(documentSnapshot.getData().get("mes").toString());

                binding.backbtn.setTextColor(inter);

                binding.namet.setTextColor(mes);
                binding.namech.setTextColor(mes);

                binding.nickt.setTextColor(mes);
                binding.nicknamech.setTextColor(mes);

                binding.aget.setTextColor(mes);
                binding.agech.setTextColor(mes);

                binding.infich.setTextColor(mes);
                binding.infot.setTextColor(mes);

                binding.iconch.setTextColor(inter);


                binding.savebtn.setTextColor(inter);

            }
        });


        binding.backbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(ChangeInfo.this, MyAccount.class);
                startActivity(i);
            }
        });

        binding.savebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Map<String, String> dat = new HashMap<>();


                if (name.getText().toString().trim().length() == 0) {
                    dat.put("Name", "default");
                } else {
                    dat.put("Name", name.getText().toString());
                }
                if (age.getText().toString().trim().length() == 0) {
                    dat.put("Age", "default");
                } else {
                    dat.put("Age", age.getText().toString());
                }
                if (nickname.getText().toString().trim().length() == 0) {
                    dat.put("Nickname", "default");
                } else {
                    dat.put("Nickname", nickname.getText().toString());
                }
                if (info.getText().toString().trim().length() == 0) {
                    dat.put("Info", "default");
                } else {
                    dat.put("Info", info.getText().toString());
                }


                db.collection("user").document(em).set(dat);




                binding.icon.setDrawingCacheEnabled(true);
                binding.icon.buildDrawingCache();
                Bitmap bitmap = ((BitmapDrawable) binding.icon.getDrawable()).getBitmap();
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
                byte[] data = baos.toByteArray();

                UploadTask uploadTask = iconsRef.putBytes(data);
                uploadTask.addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception exception) {

                    }
                }).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                    @Override
                    public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                        Intent i = new Intent(ChangeInfo.this, MyAccount.class);
                        startActivity(i);

                    }
                });



            }

        });


        binding.iconch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openGallery();



            }
        });

            }
            private void openGallery() {
                Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);
                startActivityForResult(gallery, PICK_IMAGE);
            }
            @Override
            protected void onActivityResult(int requestCode, int resultCode, Intent data) {
                super.onActivityResult(requestCode, resultCode, data);
                if (resultCode == RESULT_OK && requestCode == PICK_IMAGE) {

                    imageUri = data.getData();

                    binding.icon.setImageURI(imageUri);
                }
            }
}