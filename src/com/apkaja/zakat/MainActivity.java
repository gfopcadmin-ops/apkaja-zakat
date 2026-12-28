package com.apkaja.zakat;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Kalkulator Zakat - APK Aja (com.apkaja.zakat)
 * Zakat emas (nisab 85 gram), zakat harta/tabungan (2,5%), zakat penghasilan (2,5%),
 * zakat fitrah (2,5 kg beras per jiwa). Semua dihitung lokal, offline, tanpa iklan & tanpa izin.
 */
public class MainActivity extends Activity {

    private static final int BG = 0xFF0B1B14;
    private static final int CARD = 0xFF14291F;
    private static final int ACCENT = 0xFF2ECC71;
    private static final int GOLD = 0xFFE9C46A;
    private static final int TEXT = 0xFFF2F7F4;
    private static final int MUTED = 0xFF8FA79C;
    private static final int DARK = 0xFF06231A;
    private static final double NISAB_EMAS = 85.0;

    private SharedPreferences prefs;
    private EditText inHargaEmas, inBeratEmas, inHarta, inPenghasilan, inBeras, inJiwa;
    private TextView tvDetail;

    private int dp(float v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable round(int fill, int stroke, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(radiusDp));
        if (stroke != 0) g.setStroke(dp(1.2f), stroke);
        return g;
    }

    private TextView label(String s, int color, float size, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(size);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private EditText num(String hint, String value, boolean decimal) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setText(value);
        e.setInputType(decimal ? InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL : InputType.TYPE_CLASS_NUMBER);
        e.setTextColor(TEXT);
        e.setHintTextColor(0xFF6B8579);
        e.setTextSize(17);
        e.setSingleLine(true);
        e.setBackground(round(0xFF0D211A, 0x332ECC71, 12));
        e.setPadding(dp(10), dp(8), dp(10), dp(8));
        e.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48)));
        return e;
    }

    private LinearLayout card(LinearLayout root, String title, String sub, int topMargin) {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setBackground(round(CARD, 0, 20));
        c.setPadding(dp(14), dp(14), dp(14), dp(14));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(topMargin);
        root.addView(c, lp);
        c.addView(label(title, TEXT, 15, true));
        if (sub != null) {
            TextView s = label(sub, MUTED, 12, false);
            LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            slp.bottomMargin = dp(6);
            c.addView(s, slp);
        }
        return c;
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("zakat", MODE_PRIVATE);

        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(BG);
        sv.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(24));
        sv.addView(root);

        root.addView(label("Kalkulator Zakat", GOLD, 23, true));
        root.addView(label("Emas \u2022 harta \u2022 penghasilan \u2022 fitrah \u2014 offline, tanpa iklan, tanpa izin", MUTED, 12, false));

        LinearLayout c0 = card(root, "Harga emas hari ini (Rp/gram)", "Dipakai untuk nisab 85 gram emas. Cek harga pasar terbaru.", 16);
        inHargaEmas = num("1500000", prefs.getString("he", ""), false);
        c0.addView(inHargaEmas);

        LinearLayout c1 = card(root, "Zakat emas", "Masukkan berat emas yang disimpan (gram). Nisab 85 gram, kadar 2,5%.", 12);
        inBeratEmas = num("100", prefs.getString("be", ""), true);
        c1.addView(inBeratEmas);

        LinearLayout c2 = card(root, "Zakat harta / tabungan (maal)", "Total uang, tabungan, emas, dan piutang yang sudah dimiliki 1 tahun.", 12);
        inHarta = num("100000000", prefs.getString("ha", ""), false);
        c2.addView(inHarta);

        LinearLayout c3 = card(root, "Zakat penghasilan", "Penghasilan bruto per bulan (Rp). Nisab bulanan = nisab emas \u00f7 12.", 12);
        inPenghasilan = num("10000000", prefs.getString("pe", ""), false);
        c3.addView(inPenghasilan);

        LinearLayout c4 = card(root, "Zakat fitrah", "2,5 kg beras per jiwa \u00d7 harga beras per kg.", 12);
        inBeras = num("15000", prefs.getString("br", ""), false);
        inJiwa = num("4", prefs.getString("ji", ""), false);
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        c4.addView(row, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        row.addView(inBeras);
        View sp = new View(this);
        row.addView(sp, new LinearLayout.LayoutParams(dp(8), 1));
        row.addView(inJiwa);

        TextView btn = label("Hitung Zakat", DARK, 17, true);
        btn.setGravity(Gravity.CENTER);
        btn.setBackground(round(ACCENT, 0, 16));
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        blp.topMargin = dp(16);
        root.addView(btn, blp);
        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { hitung(); }
        });

        LinearLayout res = new LinearLayout(this);
        res.setOrientation(LinearLayout.VERTICAL);
        res.setBackground(round(0xFF0D211A, 0x552ECC71, 22));
        res.setPadding(dp(16), dp(16), dp(16), dp(16));
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        rlp.topMargin = dp(14);
        root.addView(res, rlp);
        res.addView(label("Hasil", GOLD, 12, true));
        tvDetail = label("Isi harga emas dan bagian yang ingin dihitung, lalu tekan Hitung Zakat.", MUTED, 13, false);
        tvDetail.setLineSpacing(dp(4), 1f);
        LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dlp.topMargin = dp(6);
        res.addView(tvDetail, dlp);

        LinearLayout note = new LinearLayout(this);
        note.setOrientation(LinearLayout.VERTICAL);
        note.setBackground(round(CARD, 0, 18));
        note.setPadding(dp(16), dp(14), dp(16), dp(14));
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nlp.topMargin = dp(14);
        root.addView(note, nlp);
        note.addView(label("Patokan perhitungan", TEXT, 14, true));
        TextView nt = label("\u2022 Nisab emas: 85 gram emas. Kadar zakat emas 2,5% (2,125 gram dari 85 gram).\n"
                + "\u2022 Zakat harta/tabungan: harta \u2265 nisab (85 g \u00d7 harga emas) dan tersimpan 1 tahun \u2192 2,5%.\n"
                + "\u2022 Zakat penghasilan: penghasilan bulanan \u2265 (85 g \u00d7 harga emas) \u00f7 12 \u2192 2,5%.\n"
                + "\u2022 Zakat fitrah: 2,5 kg beras (atau \u00b13,5 liter) per jiwa.", MUTED, 13, false);
        nt.setLineSpacing(dp(3), 1f);
        LinearLayout.LayoutParams ntlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        ntlp.topMargin = dp(6);
        note.addView(nt, ntlp);
        TextView dis = label("Estimasi untuk membantu menghitung; bukan lembaga resmi. Harga emas/beras mengikuti pasar setempat. Konsultasikan ke BAZNAS/LAZ atau ahli fikih untuk kasus khusus.", 0xFFB8C7BF, 12, false);
        LinearLayout.LayoutParams dislp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dislp.topMargin = dp(8);
        note.addView(dis, dislp);

        TextView footer = label("APK Aja \u2022 apkaja.com \u2022 v1.0.0", 0xFF56706A, 11, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams flp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        flp.topMargin = dp(18);
        root.addView(footer, flp);

        setContentView(sv);
        if (inHargaEmas.getText().length() > 0) hitung();
    }

    private String rp(double v) {
        DecimalFormat df = new DecimalFormat("#,##0", new DecimalFormatSymbols(new Locale("in", "ID")));
        return "Rp" + df.format(Math.round(v));
    }

    private String gram(double v) {
        DecimalFormat df = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(new Locale("in", "ID")));
        return df.format(v) + " g";
    }

    private double numOr(String s, double dflt) {
        if (s == null) return dflt;
        s = s.trim().replace(',', '.');
        if (s.isEmpty()) return dflt;
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return -1;
        }
    }

    private void hitung() {
        double he = numOr(inHargaEmas.getText().toString(), -1);
        if (he <= 0) {
            tvDetail.setText("Isi dulu harga emas per gram (angka saja, misalnya 1500000).");
            return;
        }
        double be = numOr(inBeratEmas.getText().toString(), 0);
        double ha = numOr(inHarta.getText().toString(), 0);
        double pe = numOr(inPenghasilan.getText().toString(), 0);
        double br = numOr(inBeras.getText().toString(), 0);
        double ji = numOr(inJiwa.getText().toString(), 0);
        if (be < 0 || ha < 0 || pe < 0 || br < 0 || ji < 0) {
            tvDetail.setText("Ada angka yang tidak valid. Isi angka saja (desimal pakai titik).");
            return;
        }
        prefs.edit().putString("he", inHargaEmas.getText().toString()).putString("be", inBeratEmas.getText().toString())
                .putString("ha", inHarta.getText().toString()).putString("pe", inPenghasilan.getText().toString())
                .putString("br", inBeras.getText().toString()).putString("ji", inJiwa.getText().toString()).apply();

        double nisabRp = NISAB_EMAS * he;
        StringBuilder sb = new StringBuilder();
        sb.append("Nisab 85 g emas = ").append(gram(NISAB_EMAS)).append(" \u00d7 ").append(rp(he)).append(" = ").append(rp(nisabRp)).append("\n\n");

        // Emas
        if (be > 0) {
            if (be >= NISAB_EMAS) {
                double z = be * 0.025;
                sb.append("\u2714 Zakat emas: ").append(gram(z)).append(" (setara ").append(rp(z * he)).append(")\n");
            } else {
                sb.append("\u2013 Zakat emas: belum wajib (").append(gram(be)).append(" < nisab 85 g)\n");
            }
        }
        // Harta
        if (ha > 0) {
            if (ha >= nisabRp) {
                sb.append("\u2714 Zakat harta: ").append(rp(ha * 0.025)).append(" (2,5% \u00d7 ").append(rp(ha)).append(")\n");
            } else {
                sb.append("\u2013 Zakat harta: belum wajib (harta < nisab ").append(rp(nisabRp)).append(")\n");
            }
        }
        // Penghasilan
        if (pe > 0) {
            double nisabBulan = nisabRp / 12.0;
            if (pe >= nisabBulan) {
                sb.append("\u2714 Zakat penghasilan: ").append(rp(pe * 0.025)).append("/bulan (2,5% \u00d7 ").append(rp(pe)).append(")\n");
            } else {
                sb.append("\u2013 Zakat penghasilan: belum wajib (penghasilan < nisab bulanan ").append(rp(nisabBulan)).append(")\n");
            }
        }
        // Fitrah
        if (br > 0 && ji > 0) {
            sb.append("\u2714 Zakat fitrah: ").append(rp(2.5 * ji * br)).append(" (").append(gram(2.5 * ji)).append(" beras untuk ").append((long) ji).append(" jiwa)\n");
        } else if (br > 0 && ji == 0) {
            sb.append("\u2013 Zakat fitrah: isi jumlah jiwa.\n");
        }
        if (be == 0 && ha == 0 && pe == 0 && (br == 0 || ji == 0)) {
            sb.append("Isi minimal salah satu bagian: berat emas, harta, penghasilan, atau harga beras + jiwa.");
        }
        tvDetail.setText(sb.toString());
    }
}