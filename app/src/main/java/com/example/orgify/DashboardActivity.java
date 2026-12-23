
package com.example.orgify;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import org.json.JSONArray;
import org.json.JSONObject;
import java.text.NumberFormat;
import java.util.Locale;

public class DashboardActivity extends Activity {

    TextView tvSaldoDashboard;
    Button btnAnggota, btnKasMasuk, btnKasKeluar;
    Button btnKegiatan, btnLaporan, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvSaldoDashboard = findViewById(R.id.tvSaldoDashboard);

        btnAnggota = findViewById(R.id.btnAnggota);
        btnKasMasuk = findViewById(R.id.btnKasMasuk);
        btnKasKeluar = findViewById(R.id.btnKasKeluar);
        btnKegiatan = findViewById(R.id.btnKegiatan);
        btnLaporan = findViewById(R.id.btnLaporan);
        btnLogout = findViewById(R.id.btnLogout);

        btnAnggota.setOnClickListener(v ->
                startActivity(new Intent(this, AnggotaActivity.class)));

        btnKasMasuk.setOnClickListener(v ->
                startActivity(new Intent(this, KasMasukActivity.class)));

        btnKasKeluar.setOnClickListener(v ->
                startActivity(new Intent(this, KasKeluarActivity.class)));

        btnKegiatan.setOnClickListener(v ->
                startActivity(new Intent(this, KegiatanActivity.class)));

        btnLaporan.setOnClickListener(v ->
                startActivity(new Intent(this, LaporanActivity.class)));

        btnLogout.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });

        hitungSaldo();
    }

    @Override
    protected void onResume() {
        super.onResume();
        hitungSaldo();
    }

    private void hitungSaldo() {
        long totalMasuk = hitungTotal("OrgifyKas");
        long totalKeluar = hitungTotal("OrgifyKasKeluar");

        long saldo = totalMasuk - totalKeluar;

        NumberFormat format =
                NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

        tvSaldoDashboard.setText(format.format(saldo));
    }

    private long hitungTotal(String namaPreferences) {
        SharedPreferences preferences =
                getSharedPreferences(namaPreferences, MODE_PRIVATE);

        long total = 0;

        try {
            JSONArray data = new JSONArray(
                    preferences.getString("riwayat", "[]")
            );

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
