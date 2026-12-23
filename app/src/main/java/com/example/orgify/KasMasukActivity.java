
package com.example.orgify;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.NumberFormat;
import java.util.Locale;

public class KasMasukActivity extends Activity {

    EditText etTanggal, etNamaPenyetor, etNominal, etKeterangan;
    Button btnSimpanKas, btnKembaliKas;
    LinearLayout containerKasMasuk;
    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kas_masuk);

        etTanggal = findViewById(R.id.etTanggal);
        etNamaPenyetor = findViewById(R.id.etNamaPenyetor);
        etNominal = findViewById(R.id.etNominal);
        etKeterangan = findViewById(R.id.etKeterangan);

        btnSimpanKas = findViewById(R.id.btnSimpanKas);
        btnKembaliKas = findViewById(R.id.btnKembaliKas);
        containerKasMasuk = findViewById(R.id.containerKasMasuk);

        preferences = getSharedPreferences("OrgifyKas", MODE_PRIVATE);

        tampilkanRiwayat();

        btnSimpanKas.setOnClickListener(v -> simpanKas());

        btnKembaliKas.setOnClickListener(v -> finish());
    }

    private void simpanKas() {

        String tanggal = etTanggal.getText().toString().trim();
        String nama = etNamaPenyetor.getText().toString().trim();
        String nominal = etNominal.getText().toString().trim();
        String keterangan = etKeterangan.getText().toString().trim();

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

            etTanggal.setText("");
            etNamaPenyetor.setText("");
            etNominal.setText("");
            etKeterangan.setText("");

            tampilkanRiwayat();

            Toast.makeText(this, "Kas masuk berhasil disimpan",
                    Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(this, "Nominal tidak valid",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void tampilkanRiwayat() {

        containerKasMasuk.removeAllViews();

        try {
            JSONArray data = new JSONArray(
                    preferences.getString("riwayat", "[]"));

            for (int i = data.length() - 1; i >= 0; i--) {

                JSONObject transaksi = data.getJSONObject(i);

                String tanggal = transaksi.getString("tanggal");
                String nama = transaksi.getString("nama");
                long nominal = transaksi.getLong("nominal");
                String keterangan = transaksi.getString("keterangan");

                NumberFormat format =
                        NumberFormat.getCurrencyInstance(
                                new Locale("id", "ID"));

                TextView item = new TextView(this);

                item.setText(
                        "Nama: " + nama +
                                "\nTanggal: " + tanggal +
                                "\nNominal: " + format.format(nominal) +
                                "\nKeterangan: " + keterangan
                );

                item.setTextSize(16);
                item.setTextColor(0xFF243B80);
                item.setPadding(20, 20, 20, 20);
                item.setBackgroundColor(0xFFFFFFFF);

                LinearLayout.LayoutParams params =
                        new LinearLayout.LayoutParams(
                                -1, -2);

                params.setMargins(0, 8, 0, 8);
                item.setLayoutParams(params);

                containerKasMasuk.addView(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
