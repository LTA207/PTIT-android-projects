package com.example.listviewadvanced;

import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.listviewadvanced.model.City;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView lvCity;
    ArrayList<City> cityArrayList = new ArrayList<>();
    CityAdapter adapter;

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

        lvCity = findViewById(R.id.lvCity);

        cityArrayList.add(new City("Hà Nội", R.drawable.hanoi, "https://vi.wikipedia.org/wiki/H%C3%A0_N%E1%BB%99i"));
        cityArrayList.add(new City("Hồ Chí Minh", R.drawable.hcm, "https://vi.wikipedia.org/wiki/Th%C3%A0nh_ph%E1%BB%B_H%E1%BB%93_Ch%C3%AD_Minh"));
        cityArrayList.add(new City("Đà Nẵng", R.drawable.danang, "https://vi.wikipedia.org/wiki/%C4%90%C3%A0_N%E1%BA%B5ng"));

        adapter = new CityAdapter(this, R.layout.dong_thanh_pho, cityArrayList);
        lvCity.setAdapter(adapter);

        lvCity.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, android.view.View view, int i, long l) {
                Toast.makeText(MainActivity.this, "Bạn đã xoá thành phố " + cityArrayList.get(i).getNameCity(), Toast.LENGTH_SHORT).show();
                cityArrayList.remove(i);
                adapter.notifyDataSetChanged();
                return false;
            }
        });
    }
}