package com.example.bottomnav.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.bottomnav.models.Product;

import java.util.ArrayList;

public class ProductDB extends SQLiteOpenHelper {
    SQLiteDatabase db ;
    public static final int DATABASE_VERSION = 1 ;
    public static final String DATABASE_NAME = "Product";


    public ProductDB(@Nullable Context context ) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        db = getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
    sqLiteDatabase.execSQL(Product.CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
    sqLiteDatabase.execSQL("DROP TABLE IF EXISTS "+Product.TABEL_NAME);
    onCreate(sqLiteDatabase);
    }
//    insert name
    public boolean insertProduct(String name){
        ContentValues contentValues = new ContentValues();
        contentValues.put(Product.NAME,name);
        long count = db.insert(Product.TABEL_NAME,null,contentValues);
        return count > 0;
    }

//    insert product with name and price
    public boolean insertProduct(String name, String price){
        ContentValues contentValues = new ContentValues();
        contentValues.put(Product.NAME, name);
        contentValues.put(Product.PRICE, price);
        long count = db.insert(Product.TABEL_NAME, null, contentValues);
        return count > 0;
    }

//    check if product exists
    public boolean isProductExists(String name){
        String sqlquery = "SELECT * FROM " + Product.TABEL_NAME + " WHERE " + Product.NAME + "=?";
        Cursor c = db.rawQuery(sqlquery, new String[]{name});
        boolean exists = c.getCount() > 0;
        c.close();
        return exists;
    }
//    get all notes
    public ArrayList<Product> getAllProduct(){
        ArrayList<Product> products = new ArrayList<>();
        String sqlquery = "select * from " +Product.TABEL_NAME +" order by "+ Product.ID;
        Cursor c = db.rawQuery(sqlquery,null);
        if(c.moveToFirst()){
            do{
            Product product1 = new Product();
            product1.setId(c.getInt(c.getColumnIndex(Product.ID)));
            product1.setName(c.getString(c.getColumnIndex(Product.NAME)));
            product1.setRating(c.getInt(c.getColumnIndex(Product.RATING)));
            product1.setHour_price(c.getString(c.getColumnIndex(Product.HOURE_PRICE)));
            product1.setPrice(c.getString(c.getColumnIndex(Product.PRICE)));
            product1.setImage(c.getInt(c.getColumnIndex(Product.IMAGE)));
            products.add(product1);

            }while (c.moveToNext());
        }
        c.close();
        return products ;
    }
//    delete method
    public boolean deleteProduct(int id){
        int count = db.delete(Product.TABEL_NAME,Product.ID + "=?",new String[]{String.valueOf(id)});
        return count > 0;
    }
//    update method
    public boolean updateProduct(int id,String name){
        ContentValues contentValues = new ContentValues();
        contentValues.put(Product.NAME,name);
        int count = db.update(Product.TABEL_NAME,contentValues,Product.ID+ "=?",new String[]{String.valueOf(id)});
        return  count > 0;
    }
//    db close
    public void closeDB(){
        SQLiteDatabase db=this.getReadableDatabase();
        if (db != null && db.isOpen())
            db.close();
    }
}
