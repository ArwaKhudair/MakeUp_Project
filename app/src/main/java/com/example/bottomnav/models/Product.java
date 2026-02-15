package com.example.bottomnav.models;

public class Product {
    private int id ;
    private String name;
    private int rating;
    private String price;
    private String hour_price;
    private int image ;
    public static final String TABEL_NAME="product";
    public static final String ID="id";
    public static final String NAME="name";
    public static final String RATING="rating";
    public static final String PRICE="price";
    public static final String HOURE_PRICE="hour_price";
    public static final String IMAGE="image";
    public static final String CREATE_TABLE= "CREATE TABLE "+ TABEL_NAME +
            "("+ID+ " INTEGER PRIMARY KEY AUTOINCREMENT,"
            +NAME+ " TEXT NOT NULL,"
            +RATING+ " INTEGER,"
            +PRICE+ " TEXT,"
            +HOURE_PRICE+ " TEXT,"
            +IMAGE+     " INTEGER" +")";


    public Product(int id, String name, int rating, String price, String hour_price, int image) {
        this.id = id;
        this.name = name;
        this.rating = rating;
        this.price = price;
        this.hour_price = hour_price;
        this.image = image;

    }

    public Product( ) {
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }


    public Product(int id, String name, int rating, String price, String hour_price) {
        this.id = id;
        this.name = name;
        this.rating = rating;
        this.price = price;
        this.hour_price = hour_price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getHour_price() {
        return hour_price;
    }

    public void setHour_price(String hour_price) {
        this.hour_price = hour_price;
    }

}
