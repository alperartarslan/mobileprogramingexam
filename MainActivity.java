package com.topcubasi.menuler;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editTextSayi1, editTextSayi2;
    TextView textViewSonuc;
    ListView listViewAdlar;
    Button buttonPopup,buttonOku,buttonSil,buttonKaydet;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        textViewSonuc = findViewById(R.id.textViewSonuc);
        editTextSayi1 = findViewById(R.id.editTextNumber1);
        editTextSayi2 = findViewById(R.id.editTextNumber2);
        listViewAdlar=findViewById(R.id.listViewAdlar);
        buttonPopup= findViewById(R.id.buttonPopup);
        buttonSil=findViewById(R.id.buttonSil);
        buttonOku=findViewById(R.id.buttonOku);
        buttonKaydet=findViewById(R.id.buttonEkle);
        registerForContextMenu(listViewAdlar);
        String prefAdi="ornekPref";
        SharedPreferences sharedPreferences = getSharedPreferences(prefAdi,MODE_PRIVATE);
        buttonKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               String veri1 =  editTextSayi1.getText().toString();
               int veri2 =  Integer.parseInt(editTextSayi2.getText().toString());
               SharedPreferences.Editor editor = sharedPreferences.edit();
               editor.putString("veri1",veri1);
               editor.putInt("sayi",veri2);
               editor.apply();
            }
        });
        buttonSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                /*editor.remove("veri1");
                editor.remove("sayi");*/
                editor.clear();
                editor.apply();
            }
        });
        buttonOku.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String okunan1 = sharedPreferences.getString("veri1","boş");
                int okunan2 = sharedPreferences.getInt("sayi",-1);
                textViewSonuc.setText("Okunanlar : "+okunan1+" \n"+okunan2);
            }
        });
        String [] isim=getResources().getStringArray(R.array.adlar);
        buttonPopup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popupMenu = new PopupMenu(MainActivity.this,buttonPopup);
                popupMenu.getMenuInflater().inflate(R.menu.popup_menu,popupMenu.getMenu());
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        int basilan = item.getItemId();
                        if (basilan==R.id.paylas){
                            Toast.makeText(MainActivity.this, "Paylaşma yapıldı", Toast.LENGTH_SHORT).show();
                        }
                        else if (basilan==R.id.cik){
                            finish();
                            System.exit(0);
                        }
                        return false;
                    }
                });
                popupMenu.show();

            }
        });

    }
String secilenAd;
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.option_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        int s1 = Integer.parseInt(editTextSayi1.getText().toString());
        int s2 = Integer.parseInt(editTextSayi2.getText().toString());
        if (id == R.id.topla) textViewSonuc.setText(s1 + " + " + s2 + " = " + (s1 + s2));
        else if (id == R.id.cikar) textViewSonuc.setText(s1 + " - " + s2 + " = " + (s1 - s2));
        else if (id == R.id.carp) textViewSonuc.setText(s1 + " * " + s2 + " = " + (s1 * s2));
        else if (id == R.id.bol) textViewSonuc.setText(s1 + " / " + s2 + " = " + (s1 / s2));
        else if(id==R.id.sil){
            editTextSayi1.setText(null);
            editTextSayi2.setText(null);
            textViewSonuc.setText(null);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        getMenuInflater().inflate(R.menu.context_menu, menu);
        super.onCreateContextMenu(menu, v, menuInfo);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        secilenAd= String.valueOf(listViewAdlar.getSelectedItemId());
        Toast.makeText(this, item.getTitle()+secilenAd, Toast.LENGTH_SHORT).show();
        return super.onContextItemSelected(item);
    }
}