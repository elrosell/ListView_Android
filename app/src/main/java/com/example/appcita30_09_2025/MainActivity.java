package com.example.appcita30_09_2025;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, AdapterView.OnItemClickListener {

    ListView listita;
    ArrayList<String> returnaditos = new ArrayList<>();
    basurita objetito;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        objetito = new basurita();
        returnaditos = objetito.regresa();

        listita = findViewById(R.id.list);
        listita.setOnItemClickListener(this);

        ArrayAdapter adaptadito = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item,
                returnaditos);

        listita.setAdapter(adaptadito);
    }


    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Toast.makeText(this, parent.getItemAtPosition(position).toString(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onClick(View v) {

    }
}
