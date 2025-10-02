package com.example.listviewadvanced.model;

public class City {
    private String NameCity;
    private int ImageCity;
    private String linkWiki;

    public City(String nameCity, int imageCity, String linkWiki) {
        NameCity = nameCity;
        ImageCity = imageCity;
        this.linkWiki = linkWiki;
    }

    public City() {
    }

    public String getNameCity() {
        return NameCity;
    }

    public void setNameCity(String nameCity) {
        NameCity = nameCity;
    }

    public int getImageCity() {
        return ImageCity;
    }

    public void setImageCity(int imageCity) {
        ImageCity = imageCity;
    }

    public String getLinkWiki() {
        return linkWiki;
    }

    public void setLinkWiki(String linkWiki) {
        this.linkWiki = linkWiki;
    }
}
