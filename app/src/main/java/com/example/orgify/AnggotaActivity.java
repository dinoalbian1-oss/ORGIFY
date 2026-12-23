
package com.example.orgify;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class AnggotaActivity extends Activity {

    EditText etCariAnggota;
    Button btnTambahAnggota, btnKembali;
    LinearLayout containerAnggota;

    int jumlahAnggota = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_anggota);

        etCariAnggota = findViewById(R.id.etCariAnggota);
        btnTambahAnggota = findViewById(R.id.btnTambahAnggota);
        btnKembali = findViewById(R.id.btnKembali);
        containerAnggota = findViewById(R.id.containerAnggota);

        tampilkanAnggota();

        btnTambahAnggota.setOnClickListener(v -> {
            jumlahAnggota++;
            tampilkanAnggota();

            Toast.makeText(this, "Anggota berhasil ditambahkan",
                    Toast.LENGTH_SHORT).show();
        });

        etCariAnggota.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {
                tampilkanAnggota();
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });

        btnKembali.setOnClickListener(v -> finish());
    }

    private void tampilkanAnggota() {
        containerAnggota.removeAllViews();

        String[] nama = {
                "Andi Pratama",
                "Siti Amelia",
                "Budi Santoso"
        };

        String pencarian = etCariAnggota.getText()
                .toString().toLowerCase();

        for (String anggota : nama) {
            if (anggota.toLowerCase().contains(pencarian)) {
                TextView item = new TextView(this);
                item.setText("• " + anggota);
                item.setTextSize(17);
                item.setPadding(15, 20, 15, 20);
                containerAnggota.addView(item);
            }
        }

        if (pencarian.isEmpty() && jumlahAnggota > 3) {
            for (int i = 4; i <= jumlahAnggota; i++) {
                TextView item = new TextView(this);
                item.setText("• Anggota Baru " + i);
                item.setTextSize(17);
                item.setPadding(15, 20, 15, 20);
                containerAnggota.addView(item);
            }
        }
    }
}
