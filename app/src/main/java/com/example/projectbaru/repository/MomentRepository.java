package com.example.projectbaru.repository;

import android.content.Context;

import com.example.projectbaru.database.AppDatabase;
import com.example.projectbaru.database.MomentDao;
import com.example.projectbaru.model.moment;

import java.util.List;
public class MomentRepository {

    private MomentDao momentDao;

    public MomentRepository(Context context){
        AppDatabase db = androidx.room.Room.databaseBuilder(
                        context,
                        AppDatabase.class,
                        "geo_moment_db")
                .allowMainThreadQueries()
                .build();

        momentDao = db.momentDao();
    }

    public void insert(moment moment){
        momentDao.insert(moment);
    }

    public List<moment> getAllMoment(){
        return momentDao.getAllMoment();
    }

    public void update(moment moment){
        momentDao.update(moment);
    }

    public void delete(moment moment){
        momentDao.delete(moment);
    }
}