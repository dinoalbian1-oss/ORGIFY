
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

import java.text.NumberFormat;
import java.util.Locale;

public class KasKeluarActivity extends Activity {

    EditText etTanggalKeluar, etNamaPengeluaran;
    EditText etNominalKeluar, etKeteranganKeluar;

    Button btnSimpanKeluar, btnKembaliKeluar;
    LinearLayout containerKasKeluar;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kas_keluar);

        etTanggalKeluar = findViewById(R.id.etTanggalKeluar);
        etNamaPengeluaran = findViewById(R.id.etNamaPengeluaran);
        etNominalKeluar = findViewById(R.id.etNominalKeluar);
        etKeteranganKeluar = findViewById(R.id.etKeteranganKeluar);

        btnSimpanKeluar = findViewById(R.id.btnSimpanKeluar);
        btnKembaliKeluar = findViewById(R.id.btnKembaliKeluar);

        containerKasKeluar = findViewById(R.id.containerKasKeluar);

        preferences = getSharedPreferences("OrgifyKasKeluar", MODE_PRIVATE);

        tampilkanRiwayat();

        btnSimpanKeluar.setOnClickListener(v -> simpanKasKeluar());

        btnKembaliKeluar.setOnClickListener(v -> finish());
    }

    private void simpanKasKeluar() {

        String tanggal = etTanggalKeluar.getText().toString().trim();
        String nama = etNamaPengeluaran.getText().toString().trim();
        String nominal = etNominalKeluar.getText().toString().trim();
        String keterangan = etKeteranganKeluar.getText().toString().trim();

        if (tanggal.isEmpty() || nama.isEmpty()
                || nominal.isEmpty() || keterangan.isEmpty()) {

            Toast.makeText(this, "Lengkapi semua data",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            long jumlah = Long.parseLong(nominal);

            if (jumlah <= 0) {
                Toast.makeText(this, "Nominal harus lebih dari 0",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            JSONArray data = new JSONArray(
                    preferences.getString("riwayat", "[]"));

            JSONObject transaksi = new JSONObject();

            transaksi.put("tanggal", tanggal);
            transaksi.put("nama", nama);
            transaksi.put("nominal", jumlah);
            transaksi.put("keterangan", keterangan);

            data.put(transaksi);

            preferences.edit()
                    .putString("riwayat", data.toString())
                    .apply();

            etTanggalKeluar.setText("");
            etNamaPengeluaran.setText("");
            etNominalKeluar.setText("");
            etKeteranganKeluar.setText("");

            tampilkanRiwayat();

            Toast.makeText(this, "Kas keluar berhasil disimpan",
                    Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(this, "Nominal tidak valid",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void tampilkanRiwayat() {

        containerKasKeluar.removeAllViews();

        try {
            JSONArray data = new JSONArray(
                    preferences.getString("riwayat", "[]"));

            NumberFormat format =
                    NumberFormat.getCurrencyInstance(
                            new Locale("id", "ID"));

            for (int i = data.length() - 1; i >= 0; i--) {

                JSONObject transaksi = data.getJSONObject(i);

                String tanggal = transaksi.getString("tanggal");
                String nama = transaksi.getString("nama");
                long nominal = transaksi.getLong("nominal");
                String keterangan = transaksi.getString("keterangan");

                TextView item = new TextView(this);

                item.setText(
                        "Pengeluaran: " + nama +
                                "\nTanggal: " + tanggal +
                                "\nNominal: " + format.format(nominal) +
                                "\nKeterangan: " + keterangan
                );

                item.setTextSize(16);
                item.setTextColor(0xFF243B80);
                item.setPadding(20, 20, 20, 20);
                item.setBackgroundColor(0xFFFFFFFF);

                LinearLayout.LayoutParams params =
                        new LinearLayout.LayoutParams(-1, -2);

                params.setMargins(0, 8, 0, 8);
                item.setLayoutParams(params);

                containerKasKeluar.addView(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
