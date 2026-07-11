package com.example.projectbaru;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectbaru.model.moment;
import com.example.projectbaru.repository.MomentRepository;
import android.net.Uri;

public class DetailActivity extends AppCompatActivity {

    private TextView txtJudul, txtIsi, txtTanggal, txtLatitude, txtLongitude;
    private ImageView imgDetail;
    private Button btnEdit, btnDelete, btnMaps;

    private MomentRepository repository;

    private int id;
    private double latitude;
    private double longitude;

    private String judul;
    private String isi;
    private String tanggal;
    private String foto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        imgDetail = findViewById(R.id.imgDetail);

        txtJudul = findViewById(R.id.txtJudul);
        txtIsi = findViewById(R.id.txtIsi);
        txtTanggal = findViewById(R.id.txtTanggal);
        txtLatitude = findViewById(R.id.txtLatitude);
        txtLongitude = findViewById(R.id.txtLongitude);

        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);
        btnMaps = findViewById(R.id.btnMaps);

        repository = new MomentRepository(this);

        id = getIntent().getIntExtra("id", 0);

        judul = getIntent().getStringExtra("judul");
        isi = getIntent().getStringExtra("isi");
        tanggal = getIntent().getStringExtra("tanggal");
        foto = getIntent().getStringExtra("foto");

        latitude = getIntent().getDoubleExtra("latitude", 0);
        longitude = getIntent().getDoubleExtra("longitude", 0);

        txtJudul.setText(judul);
        txtIsi.setText(isi);
        txtTanggal.setText(tanggal);
        txtLatitude.setText("Latitude : " + latitude);
        txtLongitude.setText("Longitude : " + longitude);

        if (foto != null && !foto.isEmpty()) {
            imgDetail.setImageBitmap(base64ToBitmap(foto));
        }

        btnEdit.setOnClickListener(v -> {

            Intent intent = new Intent(DetailActivity.this, AddMomentActivity.class);

            intent.putExtra("id", id);
            intent.putExtra("judul", judul);
            intent.putExtra("isi", isi);
            intent.putExtra("tanggal", tanggal);
            intent.putExtra("latitude", latitude);
            intent.putExtra("longitude", longitude);
            intent.putExtra("foto", foto);

            startActivity(intent);
            finish();

        });

        btnDelete.setOnClickListener(v -> {

            moment data = new moment();
            data.setId(id);

            repository.delete(data);

            Toast.makeText(this,
                    "Moment berhasil dihapus",
                    Toast.LENGTH_SHORT).show();

            finish();

        });

        btnMaps.setOnClickListener(v -> {

            Uri uri = Uri.parse(
                    "https://www.google.com/maps/search/?api=1&query="
                            + latitude + "," + longitude);

            Intent intent = new Intent(Intent.ACTION_VIEW, uri);

            startActivity(intent);

        });

    }

    private Bitmap base64ToBitmap(String base64) {

        byte[] decodedBytes = Base64.decode(base64, Base64.DEFAULT);

        return BitmapFactory.decodeByteArray(
                decodedBytes,
                0,
                decodedBytes.length
        );
    }
}