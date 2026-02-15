package com.example.bottomnav.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.bottomnav.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class MyProject extends AppCompatActivity {

    private FirebaseAuth mAuth;
    EditText ed_email1, ed_password1;
    String st_password, st_email;
    String TAG = "Login";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_project);
        
        mAuth = FirebaseAuth.getInstance();
        
        ed_email1 = findViewById(R.id.email1);
        ed_password1 = findViewById(R.id.password1);

        Button button = findViewById(R.id.login1);
        TextView textView = findViewById(R.id.SignUp);

        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent t = new Intent(MyProject.this, Register.class);
                startActivity(t);
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                st_email = ed_email1.getText().toString().trim();
                st_password = ed_password1.getText().toString().trim();

                if (st_email.isEmpty()) {
                    Toast.makeText(MyProject.this, "Please enter email", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (st_password.isEmpty()) {
                    Toast.makeText(MyProject.this, "Please enter password", Toast.LENGTH_SHORT).show();
                    return;
                }

                signInWithFirebase(st_email, st_password);
            }
        });
    }

    private void signInWithFirebase(String email, String password) {
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            Log.d(TAG, "signInWithEmail:success");
                            Toast.makeText(MyProject.this, "Login successful!", Toast.LENGTH_SHORT).show();
                            Intent i = new Intent(MyProject.this, MainActivity.class);
                            i.putExtra("email", st_email);
                            startActivity(i);
                            finish();
                        } else {
                            Log.w(TAG, "signInWithEmail:failure", task.getException());
                            Toast.makeText(MyProject.this, "Login failed: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }
}