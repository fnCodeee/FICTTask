package app.controller;

import java.util.Locale;
import java.text.NumberFormat;
import app.utils.*;

public class InvestmentCalculator {

  private int riskProfile;
  private int jangkaWaktu;
  private double modal_var = 0;
  private double pendapatan_var = 0;
  private double pengeluaran_var = 0;

  public InvestmentCalculator(double modal_var, double pendapatan_var, double pengeluaran_var, int riskProfile,
      int jangkaWaktu) {
    this.riskProfile = riskProfile;
    this.modal_var = modal_var;
    this.pendapatan_var = pendapatan_var;
    this.pengeluaran_var = pengeluaran_var;
    this.jangkaWaktu = jangkaWaktu;
  }

  public double sisaBulanan() {
    return pendapatan_var - pengeluaran_var;
  }

  public String kategori() {
    double sisa = sisaBulanan();
    if (sisa <= 0) {
      return color.RED + "Tidak Stabil" + color.RESET;
    } else if (sisa <= 500000) {
      return color.YELLOW + "Kurang Stabil" + color.RESET;
    } else if (sisa <= 1500000) {
      return "Cukup Stabil" + color.RESET;
    } else {
      return color.GREEN + "Stabil" + color.RESET;
    }
  }

  // Risk Profile
  public String risk_profile() {
    String result = "\nRekomendasi Investasi: ";

    switch (riskProfile) {
      case 1:
        for (int i = 0; i < rekomendasi.PERSENTASE_RENDAH.length; i++) {
          result += "\n\n- " + color.GREEN + rekomendasi.PERSENTASE_RENDAH[i] + color.RESET + " "
              + rekomendasi.INVESTASI_RENDAH[i] + color.GREEN + "Estimasi profit: " + color.RESET + rekomendasi.PROFIT_RENDAH[i];
        }
        return result;
      case 2:
        for (int i = 0; i < rekomendasi.INVESTASI_SEDANG.length; i++) {
          result += "\n\n- " + color.GREEN + rekomendasi.PERSENTASE_SEDANG[i] + color.RESET + " "
              + rekomendasi.INVESTASI_SEDANG[i] + color.GREEN + "Estimasi profit: " + color.RESET + rekomendasi.PROFIT_SEDANG[i];
        }
        return result;

      default:
        for (int i = 0; i < rekomendasi.INVESTASI_TINGGI.length; i++) {
          result += "\n\n- " + color.GREEN + rekomendasi.PERSENTASE_TINGGI[i] + color.RESET + " "
              + rekomendasi.INVESTASI_TINGGI[i] + color.GREEN + "Estimasi profit: " + color.RESET + rekomendasi.PROFIT_TINGGI[i];
        }
        return result;
    }
  }

  public String jangka_waktu() {
    String result = "";
    switch (jangkaWaktu) {
      case 1:
        result = color.YELLOW + "Jangka Pendek" + color.RESET;
        break;
      case 2:
        result = color.YELLOW + "Jangka Menengah" + color.RESET;
        break;

      default:
        result = color.YELLOW + "Jangka Panjang" + color.RESET;
        break;
    }
    return result;
  }

  public String template() {
    NumberFormat format_indo = NumberFormat.getInstance(new Locale("id", "ID"));

    String result_template = "";
    String sisa = format_indo.format(sisaBulanan());
    String pendapatan = format_indo.format(pendapatan_var);
    String pengeluaran = format_indo.format(pengeluaran_var);
    String modal = format_indo.format(modal_var);

    if (sisaBulanan() <= 0) {
      result_template = "Kondisi keuangan Anda tergolong " + color.RED + "TIDAK STABIL.\n\n" + color.RESET +

          "Pendapatan  : " + color.GREEN + "Rp " + pendapatan + "\n" + color.RESET +
          "Pengeluaran : " + color.GREEN + "Rp " + pengeluaran + "\n" + color.RESET +
          "Modal Awal  : " + color.GREEN + "Rp " + modal + "\n" + color.RESET +
          "Dana Sisa  : " + color.RED + "Rp " + sisa + "\n" + color.RESET +

          "Tujuan investasi : " + jangka_waktu() + "\n\n" +

          risk_profile() + "\n\n" +
          color.YELLOW +
          "Tujuan investasi sebaiknya direncanakan setelah kondisi\n" +
          "keuangan membaik.\n\n" +

          "Fokus utama saat ini adalah menekan pengeluaran dan\n" +
          "membangun dana darurat agar investasi lebih aman." +
          color.RESET;

    } else if (sisaBulanan() <= 500000) {

      result_template = "Kondisi keuangan Anda tergolong KURANG " + color.YELLOW + "STABIL.\n\n" + color.RESET +

          "Pendapatan  : " + color.GREEN + "Rp " + pendapatan + "\n" + color.RESET +
          "Pengeluaran : " + color.GREEN + "Rp " + pengeluaran + "\n" + color.RESET +
          "Modal Awal  : " + color.GREEN + "Rp " + modal + "\n" + color.RESET +
          "Dana Sisa  : " + color.YELLOW + "Rp " + sisa + "\n" + color.RESET +

          "Tujuan investasi : " + jangka_waktu() + "\n\n" +

          risk_profile() + "\n\n" +
          color.YELLOW +
          "Disarankan untuk mengontrol pengeluaran dan memperkuat\n" +
          "dana darurat sebelum meningkatkan risiko investasi." +
          color.RESET;

    } else if (sisaBulanan() <= 1500000) {
      result_template = "Kondisi keuangan Anda tergolong " + color.BLUE + "CUKUP STABIL.\n\n" + color.RESET +

          "Pendapatan  : " + color.GREEN + "Rp " + pendapatan + "\n" + color.RESET +
          "Pengeluaran : " + color.GREEN + "Rp " + pengeluaran + "\n" + color.RESET +
          "Modal Awal  : " + color.GREEN + "Rp " + modal + "\n" + color.RESET +
          "Dana Sisa   : " + color.GREEN + "Rp " + sisa + "\n" + color.RESET +

          "Tujuan investasi : " + jangka_waktu() + "\n\n" +

          risk_profile() + "\n\n" +

          color.YELLOW +
          "Kondisi keuangan Anda sudah cukup baik untuk mulai berinvestasi.\n" +
          "Disarankan untuk tetap menjaga stabilitas pengeluaran dan\n" +
          "meningkatkan dana sisa agar investasi dapat berkembang\n" +
          "dengan lebih optimal dan aman." +
          color.RESET;

    } else {

      result_template = "Kondisi keuangan Anda tergolong " + color.GREEN + "STABIL.\n\n" + color.RESET +

          "Pendapatan  : " + color.GREEN + "Rp " + pendapatan + "\n" + color.RESET +
          "Pengeluaran : " + color.GREEN + "Rp " + pengeluaran + "\n" + color.RESET +
          "Modal Awal  : " + color.GREEN + "Rp " + modal + "\n" + color.RESET +
          "Dana Sisa  : " + color.GREEN + "Rp " + sisa + "\n" + color.RESET +

          "Tujuan investasi : " + jangka_waktu() + "\n" +

          risk_profile() + "\n\n" +
          color.YELLOW +
          "Pertahankan pengelolaan keuangan ini agar tujuan investasi\n" +
          "dapat tercapai secara konsisten." +
          color.RESET;

    }

    return result_template;
  }

  
  // Delay Methode
  public static void delay(long ms) {
    try {
      Thread.sleep(ms);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

}