package com.example.projectbaru.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.projectbaru.model.moment;

@Database(entities = {moment.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract MomentDao momentDao();
    private static AppDatabase INSTANCE;
    public static AppDatabase getDatabase(Context context){

        if(INSTANCE == null){

            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "moment_database"
            ).allowMainThreadQueries().build();

        }

        return INSTANCE;

    }

}