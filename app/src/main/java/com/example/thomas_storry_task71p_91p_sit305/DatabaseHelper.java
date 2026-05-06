package com.example.thomas_storry_task71p_91p_sit305;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "lostfound.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE items (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "post_type TEXT, " +
                "name TEXT, " +
                "phone TEXT, " +
                "description TEXT, " +
                "date TEXT, " +
                "location TEXT, " +
                "category TEXT, " +
                "image_path TEXT)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS items");
        onCreate(db);
    }

    public long insertItem(LostFoundItem item) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("post_type", item.getPostType());
        cv.put("name", item.getName());
        cv.put("phone", item.getPhone());
        cv.put("description", item.getDescription());
        cv.put("date", item.getDate());
        cv.put("location", item.getLocation());
        cv.put("category", item.getCategory());
        cv.put("image_path", item.getImagePath());
        return db.insert("items", null, cv);
    }

    public List<LostFoundItem> getAllItems() {
        List<LostFoundItem> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM items ORDER BY date DESC", null);

        while (cursor.moveToNext()) {
            LostFoundItem item = new LostFoundItem();
            item.setId(cursor.getInt(0));
            item.setPostType(cursor.getString(1));
            item.setName(cursor.getString(2));
            item.setPhone(cursor.getString(3));
            item.setDescription(cursor.getString(4));
            item.setDate(cursor.getString(5));
            item.setLocation(cursor.getString(6));
            item.setCategory(cursor.getString(7));
            item.setImagePath(cursor.getString(8));
            list.add(item);
        }
        cursor.close();
        return list;
    }

    public List<LostFoundItem> getItemsByCategory(String category) {
        List<LostFoundItem> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM items WHERE category = ? ORDER BY date DESC", new String[]{category});

        while (cursor.moveToNext()) {
            LostFoundItem item = new LostFoundItem();
            item.setId(cursor.getInt(0));
            item.setPostType(cursor.getString(1));
            item.setName(cursor.getString(2));
            item.setPhone(cursor.getString(3));
            item.setDescription(cursor.getString(4));
            item.setDate(cursor.getString(5));
            item.setLocation(cursor.getString(6));
            item.setCategory(cursor.getString(7));
            item.setImagePath(cursor.getString(8));
            list.add(item);
        }
        cursor.close();
        return list;
    }

    public void deleteItem(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("items", "id=?", new String[]{String.valueOf(id)});
    }
}