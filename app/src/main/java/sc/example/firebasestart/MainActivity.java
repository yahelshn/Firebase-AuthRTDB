package sc.example.firebasestart;


import static sc.example.firebasestart.FBref.refPurchase;
import static sc.example.firebasestart.FBref.refUsers;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button login=findViewById(R.id.login);
        Button signup=findViewById(R.id.signup);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loginUser(view);
            }
        });
        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                createUser(view);
            }
        });
    }
    FirebaseAuth refAuth=FirebaseAuth.getInstance();
    public void createUser(View view){
        EditText email1 =findViewById(R.id.email);
        EditText name1=findViewById(R.id.name);
        String name = name1.getText().toString();
        EditText age1=findViewById(R.id.age);
        int age=Integer.parseInt(age1.getText().toString());
        EditText pass=findViewById(R.id.password);
        String email=email1.getText().toString();
        String password=pass.getText().toString();
        if(email.isEmpty()||password.isEmpty()|| name.isEmpty()){
            Toast.makeText(this,"Please fill all fields",Toast.LENGTH_SHORT).show();
        }
        else{
          refAuth.createUserWithEmailAndPassword(email,password).addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
              @Override
              public void onComplete(@NonNull Task<AuthResult> task) {
                  if (task.isSuccessful()) {
                      Toast.makeText(MainActivity.this, "User Created", Toast.LENGTH_SHORT).show();
                      refAuth.getCurrentUser().updateProfile(new UserProfileChangeRequest.Builder().setDisplayName(name).build()).
                              addOnCompleteListener(profileTask -> {
                                  if (profileTask.isSuccessful()) {
                                      FirebaseUser user = refAuth.getCurrentUser();
                                      TextView welcome = findViewById(R.id.welcome);
                                      welcome.setText("Welcome " + name);
                                      refUsers.child(user.getUid()).setValue
                                      (new User(user.getUid(), name));
                                      Intent intent=new Intent(MainActivity.this,MainActivity2.class);
                                      intent.putExtra("name",name);
                                      startActivity(intent);
                                  } else {
                                      Toast.makeText(MainActivity.this, "User not created", Toast.LENGTH_SHORT).show();
                                  }
                              });
                  }
                  else{
                      Toast.makeText(MainActivity.this, "User not created", Toast.LENGTH_SHORT).show();
                  }
              }
          });
        }
    }
    public void loginUser(View view){
        EditText email1 =findViewById(R.id.email);
        EditText pass=findViewById(R.id.password);
        String email=email1.getText().toString();
        String password=pass.getText().toString();
        if(email.isEmpty()||password.isEmpty()){
            Toast.makeText(this,"Please fill all fields",Toast.LENGTH_SHORT).show();
        }
        else{
            refAuth.signInWithEmailAndPassword(email,password).addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {
                    if (task.isSuccessful()) {
                        Toast.makeText(MainActivity.this, "User Logged in successfully", Toast.LENGTH_SHORT).show();
                        FirebaseUser user = refAuth.getCurrentUser();
                        String name=user.getDisplayName();
                        Intent intent=new Intent(MainActivity.this,MainActivity2.class);
                        intent.putExtra("name",name);
                        startActivity(intent);
                    }
                    else{
                        Toast.makeText(MainActivity.this, "User not logged in", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }
    }

    @Override
    protected void onDestroy() {
        refAuth.signOut();
        super.onDestroy();
    }
}