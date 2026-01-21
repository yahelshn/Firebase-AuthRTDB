package sc.example.firebasestart;

import static sc.example.firebasestart.FBref.refAuth;
import static sc.example.firebasestart.FBref.refPurchase;
import static sc.example.firebasestart.FBref.refUsers;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity {
    ArrayList<String> ids=new ArrayList<String>();
    ArrayList<Purchase> purchases=new ArrayList<Purchase>();
    ArrayList<String> buys=new ArrayList<String>();
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        Button airforce=findViewById(R.id.AirForce);
        Button nikepro=findViewById(R.id.Nikepro);
        Button adidas=findViewById(R.id.Adidas);
        Button filter=findViewById(R.id.filter);
        filter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity2.this,MainActivity3.class);
                startActivity(intent);
            }
        });
        airforce.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                buyAirforce(view);
            }
        });
        nikepro.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                buyNikepro(view);
            }
        });
        adidas.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                buyAdidas(view);
            }
        });
    }
    public void buyAirforce(View view){
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        Purchase purchase= new Purchase(name,200,"AirForce",refAuth.getCurrentUser().getUid());
        User user=new User(refAuth.getCurrentUser().getUid(),name);
        String uniqueID=refPurchase.push().getKey();
        refPurchase.child(uniqueID).setValue(purchase);
        refPurchase.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dS) {
                purchases.clear();
                ids.clear();
                buys.clear();
                for (DataSnapshot data : dS.getChildren()) {
                    String id = (String) data.getKey();
                    ids.add(id);
                    Purchase purchase=data.getValue(Purchase.class);
                    if(purchase.getUid().equals(refAuth.getCurrentUser().getUid())) {
                        purchases.add(purchase);
                        buys.add("Type: " + purchase.getShoeType() + ", Price: " + purchase.getPrice() + ", Buyer: " + purchase.getBuyer());
                    }
                }
                ArrayAdapter<String> adp= new ArrayAdapter<String>( MainActivity2.this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,buys);
                ListView lv=findViewById(R.id.lv);
                lv.setAdapter(adp);
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }
    public void buyNikepro(View view) {
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        Purchase purchase = new Purchase(name, 100, "Nikepro", refAuth.getCurrentUser().getUid());
        User user=new User(refAuth.getCurrentUser().getUid(),name);
        String uniqueID=refPurchase.push().getKey();
        refPurchase.child(uniqueID).setValue(purchase);
        refPurchase.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dS) {
                purchases.clear();
                ids.clear();
                buys.clear();
                for (DataSnapshot data : dS.getChildren()) {
                    String id = (String) data.getKey();
                    ids.add(id);
                    Purchase purchase=data.getValue(Purchase.class);
                    if(purchase.getUid().equals(refAuth.getCurrentUser().getUid())) {
                        purchases.add(purchase);
                        buys.add("Type: " + purchase.getShoeType() + ", Price: " + purchase.getPrice() + ", Buyer: " + purchase.getBuyer());
                    }
                }
                ArrayAdapter<String> adp= new ArrayAdapter<String>( MainActivity2.this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,buys);
                ListView lv=findViewById(R.id.lv);
                lv.setAdapter(adp);
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }
    public void buyAdidas(View view){
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        Purchase purchase= new Purchase(name,300,"Adidas",refAuth.getCurrentUser().getUid());
        User user=new User(refAuth.getCurrentUser().getUid(),name);
        String uniqueID=refPurchase.push().getKey();
        refPurchase.child(uniqueID).setValue(purchase);
        refPurchase.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dS) {
                purchases.clear();
                ids.clear();
                buys.clear();
                for (DataSnapshot data : dS.getChildren()) {
                    String id = (String) data.getKey();
                    ids.add(id);
                    Purchase purchase=data.getValue(Purchase.class);
                    if(purchase.getUid().equals(refAuth.getCurrentUser().getUid())) {
                        purchases.add(purchase);
                        buys.add("Type: " + purchase.getShoeType() + ", Price: " + purchase.getPrice() + ", Buyer: " + purchase.getBuyer());
                    }
                }
                ArrayAdapter<String> adp= new ArrayAdapter<String>( MainActivity2.this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,buys);
                ListView lv=findViewById(R.id.lv);
                lv.setAdapter(adp);
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }
    @Override
    protected void onDestroy() {
        refAuth.signOut();
        super.onDestroy();
    }
}