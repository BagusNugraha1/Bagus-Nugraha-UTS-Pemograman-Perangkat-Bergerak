package com.example.projectbaru.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.projectbaru.model.moment;
import java.util.List;

@Dao
public interface MomentDao {

    @Insert
    void insert(moment moment);

    @Update
    void update(moment moment);

    @Delete
    void delete(moment moment);

    @Query("SELECT * FROM moment")
    List<moment> getAllMoment();
}