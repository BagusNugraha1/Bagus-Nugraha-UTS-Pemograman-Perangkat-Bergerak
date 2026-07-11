package com.example.projectbaru;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.example.projectbaru.model.moment;
import com.example.projectbaru.repository.MomentRepository;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.io.ByteArrayOutputStream;

public class AddMomentActivity extends AppCompatActivity {

    private EditText etJudul, etIsi, etTanggal, etLatitude, etLongitude;
    private Button btnSimpan, btnFoto, btnLokasi;
    private ImageView imgFoto;
    private MomentRepository repository;
    private Bitmap bitmapFoto;
    private ActivityResultLauncher<Intent> cameraLauncher;
    private FusedLocationProviderClient fusedLocationClient;
    private int id = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_moment);
        etJudul = findViewById(R.id.etJudul);
        etIsi = findViewById(R.id.etIsi);
        etTanggal = findViewById(R.id.etTanggal);
        etLatitude = findViewById(R.id.etLatitude);
        etLongitude = findViewById(R.id.etLongitude);
        btnSimpan = findViewById(R.id.btnSimpan);
        btnFoto = findViewById(R.id.btnFoto);
        btnLokasi = findViewById(R.id.btnLokasi);
        imgFoto = findViewById(R.id.imgFoto);
        repository = new MomentRepository(this);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {

                    if (result.getResultCode() == RESULT_OK &&
                            result.getData() != null &&
                            result.getData().getExtras() != null) {

                        Bitmap bitmap = (Bitmap) result.getData()
                                .getExtras()
                                .get("data");

                        if (bitmap != null) {
                            bitmapFoto = bitmap;
                            imgFoto.setImageBitmap(bitmap);
                        }
                    }

                });
        btnFoto.setOnClickListener(v -> {

            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.CAMERA)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.CAMERA},
                        100);

            } else {

                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                cameraLauncher.launch(intent);

            }

        });
        btnLokasi.setOnClickListener(v -> {

            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_FINE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        200);

            } else {

                getLocation();

            }

        });
        id = getIntent().getIntExtra("id", 0);
        if (id != 0) {

            etJudul.setText(getIntent().getStringExtra("judul"));
            etIsi.setText(getIntent().getStringExtra("isi"));
            etTanggal.setText(getIntent().getStringExtra("tanggal"));
            etLatitude.setText(String.valueOf(
                    getIntent().getDoubleExtra("latitude", 0)));
            etLongitude.setText(String.valueOf(
                    getIntent().getDoubleExtra("longitude", 0)));
            btnSimpan.setText("Update Moment");
        }
        btnSimpan.setOnClickListener(v -> {
            moment data = new moment();
            data.setId(id);
            data.setJudul(etJudul.getText().toString());
            data.setIsiCatatan(etIsi.getText().toString());
            data.setTanggal(etTanggal.getText().toString());
            if (bitmapFoto != null) {
                data.setFoto(bitmapToBase64(bitmapFoto));
            }
            if (!etLatitude.getText().toString().isEmpty()) {
                data.setLatitude(Double.parseDouble(
                        etLatitude.getText().toString()));
            }
            if (!etLongitude.getText().toString().isEmpty()) {
                data.setLongitude(Double.parseDouble(
                        etLongitude.getText().toString()));
            }
            if (id == 0) {
                repository.insert(data);

                Toast.makeText(this,
                        "Moment berhasil disimpan",
                        Toast.LENGTH_SHORT).show();
            } else {
                repository.update(data);

                Toast.makeText(this,
                        "Moment berhasil diperbarui",
                        Toast.LENGTH_SHORT).show();
            }

            finish();

        });

    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String[] permissions,
                                           int[] grantResults) {

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == 100 &&
                grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {

            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            cameraLauncher.launch(intent);

        }

        if (requestCode == 200 &&
                grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {

            getLocation();

        }

    }

    @SuppressLint("MissingPermission")
    private void getLocation() {

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(location -> {

                    if (location != null) {

                        etLatitude.setText(
                                String.valueOf(location.getLatitude()));

                        etLongitude.setText(
                                String.valueOf(location.getLongitude()));

                        Toast.makeText(this,
                                "Lokasi berhasil diambil",
                                Toast.LENGTH_SHORT).show();

                    } else {

                        Toast.makeText(this,
                                "Lokasi tidak ditemukan",
                                Toast.LENGTH_SHORT).show();

                    }

                });

    }

    private String bitmapToBase64(Bitmap bitmap) {

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        bitmap.compress(
                Bitmap.CompressFormat.JPEG,
                80,
                outputStream
        );

        byte[] bytes = outputStream.toByteArray();

        return Base64.encodeToString(bytes, Base64.DEFAULT);

    }

}