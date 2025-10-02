package com.example.listviewbasic;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editText;
    ListView lsView;
    Button btnThem, btnCapnhat;
    ArrayList<String> arrayListMonhoc;
    ArrayAdapter adapter;
    int pos;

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

        AnhXa();

        btnThem.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                String monhoc = editText.getText().toString();
                arrayListMonhoc.add(monhoc);
                adapter.notifyDataSetChanged();
                editText.setText("");
            }
        });

        btnCapnhat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(pos != -1){
                    arrayListMonhoc.set(pos, editText.getText().toString());
                    adapter.notifyDataSetChanged();
                }
                pos = -1;
                editText.setText("");
            }
        });

        lsView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                editText.setText(arrayListMonhoc.get(i));
                pos = i;
            }
        });

        lsView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                Toast.makeText(MainActivity.this, arrayListMonhoc.get(i), Toast.LENGTH_LONG).show();
                arrayListMonhoc.remove(i);
                adapter.notifyDataSetChanged();
                return false;
            }
        });
    }

    public void AnhXa(){
        lsView = findViewById(R.id.lsView);
        editText = findViewById(R.id.edText);
        btnThem = findViewById(R.id.btnThem);
        btnCapnhat = findViewById(R.id.btnCapnhat);

        arrayListMonhoc = new ArrayList<>();
        arrayListMonhoc.add("Android");
        arrayListMonhoc.add("PHP");
        arrayListMonhoc.add("Java");
        arrayListMonhoc.add("Hadoop");
        arrayListMonhoc.add("Sap");
        arrayListMonhoc.add("Python");
        arrayListMonhoc.add("Ajax");
        arrayListMonhoc.add("C++");
        arrayListMonhoc.add("Ruby");
        arrayListMonhoc.add("Rails");

        adapter = new ArrayAdapter(MainActivity.this, android.R.layout.simple_list_item_1, arrayListMonhoc);
        lsView.setAdapter(adapter);

    }

}