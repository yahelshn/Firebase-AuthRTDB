package sc.example.firebasestart;

import static sc.example.firebasestart.FBref.refAuth;
import static sc.example.firebasestart.FBref.refPurchase;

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

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class MainActivity3 extends AppCompatActivity {
    ArrayList<String> ids=new ArrayList<String>();
    ArrayList<Purchase> purchases=new ArrayList<Purchase>();
    ArrayList<String> buys=new ArrayList<String>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);
        Button nikepro=findViewById(R.id.Nikepro);
        Button airforce=findViewById(R.id.AirForce);
        Button adidas=findViewById(R.id.Adidas);
        nikepro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Query query=refPurchase.orderByChild("shoeType").equalTo("Nikepro");
                query.addListenerForSingleValueEvent(new ValueEventListener() {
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
                        ArrayAdapter<String> adp= new ArrayAdapter<String>( MainActivity3.this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,buys);
                        ListView lv=findViewById(R.id.lv);
                        lv.setAdapter(adp);
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                    }
                });
            }
        });
        airforce.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Query query=refPurchase.orderByChild("shoeType").equalTo("AirForce");
                query.addListenerForSingleValueEvent(new ValueEventListener() {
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
                        ArrayAdapter<String> adp= new ArrayAdapter<String>( MainActivity3.this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,buys);
                        ListView lv=findViewById(R.id.lv);
                        lv.setAdapter(adp);
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                    }
                });
            }
        });
        adidas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Query query=refPurchase.orderByChild("shoeType").equalTo("Adidas");
                query.addListenerForSingleValueEvent(new ValueEventListener() {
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
                        ArrayAdapter<String> adp= new ArrayAdapter<String>( MainActivity3.this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,buys);
                        ListView lv=findViewById(R.id.lv);
                        lv.setAdapter(adp);
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                    }
                });
            }
        });

    }
}