package com.example.listviewadvanced;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.listviewadvanced.model.City;

import java.util.List;

public class CityAdapter extends BaseAdapter {
    private Context context;
    private int layout;
    private List<City> cityList;

    public CityAdapter(Context context, int layout, List<City> cityList) {
        this.context = context;
        this.layout = layout;
        this.cityList = cityList;
    }

    @Override
    public int getCount() {
        return cityList.size();
    }

    @Override
    public Object getItem(int i) {
        return cityList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return 0;
    }

    @Override
    public View getView(int i, View convertView, ViewGroup viewGroup) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        convertView = inflater.inflate(layout, null);
        TextView txtNameCity = convertView.findViewById(R.id.txtTen);
        TextView txtLinkWiki = convertView.findViewById(R.id.txtlink);
        ImageView imgCity = convertView.findViewById(R.id.imgHinh);
        City city = cityList.get(i);
        txtNameCity.setText(city.getNameCity());
        txtLinkWiki.setText(city.getLinkWiki());
        imgCity.setImageResource(city.getImageCity());
        return convertView;
    }
}
