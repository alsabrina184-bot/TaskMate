package com.example.taskmate;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Nama Database dan Versi
    private static final String DATABASE_NAME = "TaskMateDB";
    private static final int DATABASE_VERSION = 1;

    // Nama Tabel dan Kolom
    private static final String TABLE_NAME = "tbl_task";
    private static final String COL_ID = "id";
    private static final String COL_JUDUL = "judul";
    private static final String COL_DESKRIPSI = "deskripsi";
    private static final String COL_DEADLINE = "deadline";
    private static final String COL_IS_COMPLETE = "isComplete"; // Atribut boolean di UML

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // SQL untuk membuat tabel sesuai struktur sistem TaskMate
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_JUDUL + " TEXT, " +
                COL_DESKRIPSI + " TEXT, " +
                COL_DEADLINE + " TEXT, " +
                COL_IS_COMPLETE + " INTEGER DEFAULT 0)"; // 0 = false, 1 = true
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }


    public boolean insertTask(String judul, String deskripsi, String deadline) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_JUDUL, judul);
        cv.put(COL_DESKRIPSI, deskripsi);
        cv.put(COL_DEADLINE, deadline);
        cv.put(COL_IS_COMPLETE, 0);

        long result = db.insert(TABLE_NAME, null, cv);
        return result != -1;
    }


    public Cursor queryAllTasks() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }


    public boolean deleteTask(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_NAME, COL_ID + "=?", new String[]{String.valueOf(id)}) > 0;
    }


    public SQLiteDatabase openDatabase() {
        return this.getWritableDatabase();
    }
}