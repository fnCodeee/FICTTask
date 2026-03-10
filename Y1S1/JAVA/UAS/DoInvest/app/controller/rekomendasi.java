package app.controller;

import app.utils.color;

public class rekomendasi {

        // example array jenis investasi
        public static final String[] PERSENTASE_RENDAH = {
                        "40%", "30%", "20%", "10%"
        };
        public static final String[] PERSENTASE_SEDANG = {
                        "40%", "30%", "20%", "10%"
        };
        public static final String[] PERSENTASE_TINGGI = {
                        "30%", "30%", "20%", "20%"
        };

        public static final String[] INVESTASI_RENDAH = {
                        "Reksa Dana\n \"\"cocok untuk investor pemula karena dikelola oleh manajer investasi profesional\n  dan memiliki diversifikasi aset sehingga risiko kerugian dapat ditekan\"\n ",

                        "Emas\n  \"\"cocok sebagai instrumen penyimpan nilai karena harganya relatif stabil\n  serta mampu melindungi aset dari inflasi dan ketidakpastian ekonomi\"\n ",

                        "Deposito\n  \"\"cocok bagi investor yang mengutamakan keamanan dana karena memberikan\n  bunga tetap dan memiliki risiko sangat rendah dibanding instrumen lain\"\n",

                        "Dana Darurat\n  \"\"cocok untuk menjaga kestabilan keuangan karena dapat digunakan saat\n  terjadi kondisi mendesak tanpa mengganggu investasi utama\"\n ",
        };

        public static final String[] INVESTASI_SEDANG = {
                        "Reksa Dana\n  \"cocok untuk investor dengan tujuan jangka menengah karena memberikan\n  keseimbangan antara potensi keuntungan dan tingkat risiko yang terkendali\"\n  ",

                        "Emas\n  \"cocok sebagai aset penyeimbang portofolio karena mampu menjaga nilai\n  investasi ketika terjadi fluktuasi pada instrumen berisiko lebih tinggi\"\n  ",

                        "Crypto\n  \"cocok bagi investor yang siap menerima fluktuasi harga karena memiliki\n  potensi pertumbuhan nilai yang tinggi dalam jangka menengah\"\n  ",

                        "Dana Darurat\n \"cocok untuk menjaga keamanan finansial agar investor tidak perlu menjual\n  aset investasi saat menghadapi kondisi darurat\"\n  ",
        };

        public static final String[] INVESTASI_TINGGI = {
                        "Crypto\n  \"cocok untuk investor agresif karena pergerakan harganya sangat fluktuatif\n  namun memberikan peluang keuntungan besar dalam waktu relatif singkat\"\n  ",

                        "Saham Global\n  \"cocok bagi investor jangka panjang karena memberikan akses ke perusahaan\n  besar dunia dengan potensi pertumbuhan yang tinggi meskipun berisiko\"\n  ",

                        "Reksa Dana\n  \"cocok sebagai pendukung diversifikasi agar risiko ekstrem dari investasi\n  agresif dapat ditekan dan portofolio tetap lebih stabil\"\n  ",

                        "Emas\n  \"cocok sebagai aset pelindung nilai karena dapat membantu menjaga kestabilan\n  portofolio ketika pasar mengalami penurunan tajam\"\n  ",
        };

        public static final String[] PROFIT_RENDAH = {
                        "4–6% per tahun",
                        "3–5% per tahun",
                        "3–4% per tahun",
                        "0–2% per tahun"
        };

        public static final String[] PROFIT_SEDANG = {
                        "6–10% per tahun",
                        "4–6% per tahun",
                        "10–20% per tahun",
                        "0–2% per tahun"
        };

        public static final String[] PROFIT_TINGGI = {
                        "20–50% per tahun",
                        "10–15% per tahun",
                        "8–12% per tahun",
                        "4–6% per tahun"
        };
}
