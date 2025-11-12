package database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "wikigames.db";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE usuarios(id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, password TEXT)");
        db.execSQL("CREATE TABLE notas(id INTEGER PRIMARY KEY AUTOINCREMENT, texto TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS notas");
        onCreate(db);
    }

    public void insertDefaultUserIfNotExists() {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM usuarios WHERE username='admin'", null);
        if (cursor.getCount() == 0) {
            ContentValues cv = new ContentValues();
            cv.put("username", "admin");
            cv.put("password", "1234");
            db.insert("usuarios", null, cv);
        }
        cursor.close();
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM usuarios WHERE username=? AND password=?", new String[]{username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public boolean insertarNota(String texto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("texto", texto);
        long result = db.insert("notas", null, cv);
        return result != -1;
    }

    public String obtenerNotas() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT texto FROM notas", null);
        StringBuilder sb = new StringBuilder();
        while (cursor.moveToNext()) {
            sb.append("- ").append(cursor.getString(0)).append("\n");
        }
        cursor.close();
        return sb.toString();
    }
}
