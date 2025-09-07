package com.c179.tarushi_beria;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String Database_name = "data";
    public static final String Table_name = "questions_answers";
    public static final String id = "id";
    public static final String page_id = "page_id";
    public static final String question = "question";
    public static final String answer = "answer";

    public DatabaseHelper(@Nullable Context context) {
        super(context, Database_name, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table "+ Table_name+" (ID INTEGER PRIMARY KEY AUTOINCREMENT, question TEXT, answer TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS "+Table_name);
        onCreate(db);
    }

    public boolean insertData(String question, String answer){
        SQLiteDatabase db = this.getWritableDatabase();
//        onCreate(db);
        ContentValues cv = new ContentValues();
        cv.put("question",question);
        cv.put("answer",answer);
        Long result = db.insert(Table_name, null, cv);
        if(result == -1){
            return false;
        }else{
            return true;
        }
    }

    public Cursor showdata(){
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("select * from "+Table_name, null);
        return cursor;
    }
}
