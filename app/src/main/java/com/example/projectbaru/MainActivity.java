package com.example.projectbaru;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.projectbaru.adapter.MomentAdapter;
import com.example.projectbaru.model.moment;
import com.example.projectbaru.repository.MomentRepository;
import com.google.android.material.button.MaterialButton;
import java.util.List;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MaterialButton btnTambah;
    private MomentRepository repository;
    private MomentAdapter adapter;
    private List<moment> momentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerMoment);
        btnTambah = findViewById(R.id.btnTambah);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        repository = new MomentRepository(this);

        btnTambah.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddMomentActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {

        momentList = repository.getAllMoment();

        adapter = new MomentAdapter(momentList, moment -> {

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            intent.putExtra("id", moment.getId());
            intent.putExtra("judul", moment.getJudul());
            intent.putExtra("isi", moment.getIsiCatatan());
            intent.putExtra("tanggal", moment.getTanggal());
            intent.putExtra("latitude", moment.getLatitude());
            intent.putExtra("longitude", moment.getLongitude());
            intent.putExtra("foto", moment.getFoto());

            startActivity(intent);

        });

        recyclerView.setAdapter(adapter);
    }
}