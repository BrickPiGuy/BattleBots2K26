package com.example.battlebots;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class BotDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "battle_bots.db";
    private static final int DATABASE_VERSION = 2;
    private static final String TABLE_BOTS = "bots";

    //Robots characteristics
    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_TYPE = "type";
    private static final String COL_POWER = "power";
    private static final String COL_HEALTH = "health";
    private static final String COL_WINS = "wins";
    private static final String COL_LOSSES = "losses";
    private static final String COL_IMAGE_URL = "imageUrl";

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String createTable =
                "CREATE TABLE " + TABLE_BOTS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " TEXT, " +
                        COL_TYPE + " TEXT, " + COL_POWER + " INTEGER, " +
                        COL_HEALTH + " INTEGER, " + COL_WINS + " INTEGER, " +
                        COL_LOSSES + " INTEGER, " + COL_IMAGE_URL + " TEXT)";
        sqLiteDatabase.execSQL(createTable);
    }

    //Use onUpgrade to refresh DB after changes
    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_BOTS);
        onCreate(sqLiteDatabase);
    }

    public BotDatabaseHelper(Context context)
    {
        super(context,DATABASE_NAME,null,DATABASE_VERSION);
    }

    public void addBot(Bot bot)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, bot.getName());
        values.put(COL_TYPE, bot.getType());
        values.put(COL_POWER, bot.getPower());
        values.put(COL_HEALTH, bot.getHealth());
        values.put(COL_WINS, bot.getWins());
        values.put(COL_LOSSES, bot.getLosses());
        values.put(COL_IMAGE_URL, bot.getImageUrl());

        db.insert(TABLE_BOTS, null, values);
        db.close();
    }

    public ArrayList<Bot> getAllBots()
    {
        ArrayList<Bot> bots = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_BOTS, null);

        if(cursor.moveToFirst())
        {
            do {
                Bot bot = new Bot(cursor.getType(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3),
                        cursor.getInt(4),
                        cursor.getInt(5),
                        cursor.getInt(6),
                        cursor.getString(7)
                );
                bots.add(bot);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return bots;
    }

    public void updateBattleRecord(Bot bot)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_WINS, bot.getWins());
        values.put(COL_LOSSES, bot.getLosses());

        db.update(TABLE_BOTS, values, COL_ID + " = ?",
                new String[]{String.valueOf(bot.getId())});
        db.close();
    }

    public void deleteBot(int id)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_BOTS, COL_ID + " = ?",
                new String[]{String.valueOf(id)});
        db.close();
    }
}
