
package com.example.orgify;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.NumberFormat;
import java.util.Locale;

public class LaporanActivity extends Activity {

    TextView tvTotalMasuk, tvTotalKeluar, tvSaldo;
    Button btnRefreshLaporan, btnKembaliLaporan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_laporan);

        tvTotalMasuk = findViewById(R.id.tvTotalMasuk);
        tvTotalKeluar = findViewById(R.id.tvTotalKeluar);
        tvSaldo = findViewById(R.id.tvSaldo);

        btnRefreshLaporan = findViewById(R.id.btnRefreshLaporan);
        btnKembaliLaporan = findViewById(R.id.btnKembaliLaporan);

        hitungLaporan();

        btnRefreshLaporan.setOnClickListener(v -> hitungLaporan());

        btnKembaliLaporan.setOnClickListener(v -> finish());
    }

    private void hitungLaporan() {

        long totalMasuk = hitungTotal("OrgifyKas");
        long totalKeluar = hitungTotal("OrgifyKasKeluar");

        long saldo = totalMasuk - totalKeluar;

        NumberFormat format =
                NumberFormat.getCurrencyInstance(
                        new Locale("id", "ID"));

        tvTotalMasuk.setText(
                "Total Kas Masuk: " + format.format(totalMasuk));

        tvTotalKeluar.setText(
                "Total Kas Keluar: " + format.format(totalKeluar));

        tvSaldo.setText(
                "Saldo Akhir: " + format.format(saldo));
    }

    private long hitungTotal(String namaPreferences) {

        SharedPreferences preferences =
                getSharedPreferences(namaPreferences, MODE_PRIVATE);

        long total = 0;

        try {
            JSONArray data = new JSONArray(
                    preferences.getString("riwayat", "[]"));

            for (int i = 0; i < data.length(); i++) {

                JSONObject transaksi = data.getJSONObject(i);

                total += transaksi.getLong("nominal");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }
}
