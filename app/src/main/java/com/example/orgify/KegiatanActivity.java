
package com.example.orgify;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

public class KegiatanActivity extends Activity {

    EditText etNamaKegiatan, etTanggalKegiatan;
    EditText etLokasiKegiatan, etPenanggungJawab;
    EditText etKeteranganKegiatan;

    Button btnSimpanKegiatan, btnKembaliKegiatan;
    LinearLayout containerKegiatan;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kegiatan);

        etNamaKegiatan = findViewById(R.id.etNamaKegiatan);
        etTanggalKegiatan = findViewById(R.id.etTanggalKegiatan);
        etLokasiKegiatan = findViewById(R.id.etLokasiKegiatan);
        etPenanggungJawab = findViewById(R.id.etPenanggungJawab);
        etKeteranganKegiatan = findViewById(R.id.etKeteranganKegiatan);

        btnSimpanKegiatan = findViewById(R.id.btnSimpanKegiatan);
        btnKembaliKegiatan = findViewById(R.id.btnKembaliKegiatan);

        containerKegiatan = findViewById(R.id.containerKegiatan);

        preferences = getSharedPreferences(
                "OrgifyKegiatan", MODE_PRIVATE);

        tampilkanKegiatan();

        btnSimpanKegiatan.setOnClickListener(v -> simpanKegiatan());

        btnKembaliKegiatan.setOnClickListener(v -> finish());
    }

    private void simpanKegiatan() {

        String nama = etNamaKegiatan.getText().toString().trim();
        String tanggal = etTanggalKegiatan.getText().toString().trim();
        String lokasi = etLokasiKegiatan.getText().toString().trim();
        String pj = etPenanggungJawab.getText().toString().trim();
        String keterangan = etKeteranganKegiatan.getText().toString().trim();

        if (nama.isEmpty() || tanggal.isEmpty()
                || lokasi.isEmpty() || pj.isEmpty()
                || keterangan.isEmpty()) {

            Toast.makeText(this, "Lengkapi semua data kegiatan",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            JSONArray data = new JSONArray(
                    preferences.getString("riwayat", "[]"));

            JSONObject kegiatan = new JSONObject();

            kegiatan.put("nama", nama);
            kegiatan.put("tanggal", tanggal);
            kegiatan.put("lokasi", lokasi);
            kegiatan.put("pj", pj);
            kegiatan.put("keterangan", keterangan);

            data.put(kegiatan);

            preferences.edit()
                    .putString("riwayat", data.toString())
                    .apply();

            etNamaKegiatan.setText("");
            etTanggalKegiatan.setText("");
            etLokasiKegiatan.setText("");
            etPenanggungJawab.setText("");
            etKeteranganKegiatan.setText("");

            tampilkanKegiatan();

            Toast.makeText(this, "Kegiatan berhasil disimpan",
                    Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(this, "Gagal menyimpan kegiatan",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void tampilkanKegiatan() {

        containerKegiatan.removeAllViews();

        try {
            JSONArray data = new JSONArray(
                    preferences.getString("riwayat", "[]"));

            for (int i = data.length() - 1; i >= 0; i--) {

                JSONObject kegiatan = data.getJSONObject(i);

                TextView item = new TextView(this);

                item.setText(
                        "Nama Kegiatan: " + kegiatan.getString("nama") +
                                "\nTanggal: " + kegiatan.getString("tanggal") +
                                "\nLokasi: " + kegiatan.getString("lokasi") +
                                "\nPenanggung Jawab: " + kegiatan.getString("pj") +
                                "\nKeterangan: " + kegiatan.getString("keterangan")
                );

                item.setTextSize(15);
                item.setTextColor(0xFF243B80);
                item.setPadding(20, 20, 20, 20);
                item.setBackgroundColor(0xFFFFFFFF);

                LinearLayout.LayoutParams params =
                        new LinearLayout.LayoutParams(-1, -2);

                params.setMargins(0, 8, 0, 8);
                item.setLayoutParams(params);

                containerKegiatan.addView(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
