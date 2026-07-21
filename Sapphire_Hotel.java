/**
 * Pertemuan 14 - Saphhire Hotel
 * Tugas Besar : Sapphire Hotel
 * @author : 2573006 - Annabelle Callista Zayne
 *           2573002 - Miracle Mahanaim Muliawan
 *           2573012 - Marchel Dwi Putra Yulianto
 *           2573038 - Moses Jelani
 * @version : 09/01/2026
 */

import java.util.Scanner;

public class Sapphire_Hotel {
    private static String listSuite[] = new String[]{"Regular Suite", "Executive Suite", "Family Suite", "Royal Suite", "Presidential Suite"};
    private static int listHargaKamar[] = new int[]{500000, 1000000, 1500000, 2000000, 2500000};
    private static int listKamarKosong[] = new int[]{10, 0, 0, 7, 8};
    private static int listKamarIsi[] = new int[]{5, 8, 6, 5, 0};
    private static int listKamarReserved[] = new int[]{15, 12, 6, 5, 0};
    private static String listTambahan[] = new String[]{"Extra Blanket", "Extra Pillow", "Extra Bed", "Baby Cot"};
    private static int listHargaTambahan[] = new int[]{25000, 50000, 100000, 150000};


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("-------- SAPPHIRE HOTEL --------");
        System.out.println("--------------------------------");
        System.out.println("1. Admin");
        System.out.println("2. Konsumen");
        System.out.print("Login sebagai (1/2): ");
        int user = sc.nextInt();
        System.out.println("--------------------------------");
        
        if (user == 1) {
            PageAdmin(sc);
        } else if (user == 2) {
            PageKonsumen(sc);
        } else {
            System.out.println("Pilihan tidak valid!");
        }
        sc.close();
    }

    public static void PageAdmin(Scanner sc) {
        Boolean sukses = false;
        int maxcoba = 3;
        int coba = 0;
        int sisa = 0;
        
        while (!sukses) {
            System.out.print("Username: ");
            String username = sc.next();
            System.out.print("Password: ");
            String password = sc.next();
            
            if (username.equals("adminsapphire") && password.equals("admin123")) {
                System.out.println("Login Sukses! Selamat Datang " + username + "!");
                System.out.println("--------------------------------");
                sukses = true;
            } else {
                coba++;
                sisa = maxcoba - coba;
                if (sisa > 0) {
                    System.out.println("Username atau password Anda salah! Sisa percobaan sebanyak " + sisa + " kali lagi.");
                    System.out.println("--------------------------------");
                } else {
                    System.out.println("Akses ditolak! Maximal percobaan login sudah tercapai.");
                    System.out.println("--------------------------------");
                    return;
                }
            }
        }
        
        int kegiatan = 0;
        while (kegiatan != 6) {
            System.out.println("Apa yang mau dilakukan hari ini?");
            System.out.println("1. Cek ketersediaan kamar");
            System.out.println("2. Reservasi kamar on site");
            System.out.println("3. Cek data dan kebutuhan penghuni kamar");
            System.out.println("4. Cek jadwal check-in dan check-out hari ini");
            System.out.println("5. Penyewaan barang tambahan");
            System.out.println("6. Keluar");
            System.out.print("Pilih kebutuhan Anda: ");
            kegiatan = sc.nextInt();
            System.out.println("--------------------------------");
            
            switch (kegiatan) {
                case 1:
                    KetersediaanKamar();
                    break;
                case 2:
                    Reservasi(sc);
                    break;
                case 3:
                    CekDataPenghuni();
                    break;
                case 4:
                    CekJadwalCheckInOut();
                    break;
                case 5:
                    PenyewaanBarangTambahan(sc);
                    break;
                case 6:
                    System.out.println("Terima kasih! Sampai jumpa.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
                    break;
            }
        }
    }

    public static void PageKonsumen(Scanner sc) {
        Boolean sukses = false;
        int maxcoba = 3;
        int coba = 0;
        int sisa = 0;

        while (!sukses) {
            System.out.print("Username: ");
            String username = sc.next();
            System.out.print("Password: ");
            String password = sc.next();
            
            if (username.equals("MosJ") && password.equals("mojes147")) {
                System.out.println("Login Sukses! Selamat Datang " + username + "!");
                System.out.println("--------------------------------");
                sukses = true;
            } else {
                coba++;
                sisa = maxcoba - coba;
                if (sisa > 0) {
                    System.out.println("Username atau password Anda salah! Sisa percobaan sebanyak " + sisa + " kali lagi.");
                    System.out.println("--------------------------------");
                } else {
                    System.out.println("Akses ditolak! Maximal percobaan login sudah tercapai.");
                    System.out.println("--------------------------------");
                    return;
                }
            }
        }

        int kegiatan = 0;
        while (kegiatan != 4) {
            System.out.println("Apa yang mau dilakukan hari ini?");
            System.out.println("1. Cek ketersediaan kamar");
            System.out.println("2. Reservasi kamar");
            System.out.println("3. Riwayat Transaksi");
            System.out.println("4. Keluar");
            System.out.print("Pilih kebutuhan Anda: ");
            kegiatan = sc.nextInt();
            System.out.println("--------------------------------");
            
            switch (kegiatan) {
                case 1:
                    KetersediaanKamar();
                    break;
                case 2:
                    Reservasi(sc);
                    break;
                case 3:
                    System.out.println("Fitur riwayat transaksi belum tersedia.");
                    break;
                case 4:
                    System.out.println("Terima kasih! Sampai jumpa.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
                    break;
            }
        }
    }

    public static void Reservasi(Scanner sc) {
        int totalHargaKeseluruhan = 0;
        boolean tambahKamarLagi = true;
        
        while (tambahKamarLagi) {
            int[] hasilReservasiKamar = ReservasiKamar(sc);
            int pilihanKamar = hasilReservasiKamar[0];
            int totalKamar = hasilReservasiKamar[1];
            int hari = hasilReservasiKamar[2];
            
            if (pilihanKamar != -1 && totalKamar > 0 && hari > 0) {
                int[] hasilReservasiTambahan = ReservasiTambahan(sc);
                int pilihanTambahan = hasilReservasiTambahan[0];
                int totalTambahan = hasilReservasiTambahan[1];
                
                // Calculate price directly
                double hargaKamar = listHargaKamar[pilihanKamar];
                double hargaTambahan = (pilihanTambahan != -1) ? listHargaTambahan[pilihanTambahan] : 0;
                double subtotal = (hargaKamar * totalKamar + hargaTambahan * totalTambahan) * hari;
                double pajak = subtotal * 0.1;
                double totalHarga = subtotal + pajak;
                totalHargaKeseluruhan += (int)totalHarga;

                // Display order summary
                System.out.println("--------------------------------");
                System.out.println("RINGKASAN PESANAN:");
                System.out.println("Kamar: " + listSuite[pilihanKamar]);
                System.out.println("Jumlah Kamar: " + totalKamar);
                System.out.println("Malam: " + hari);
                if (pilihanTambahan != -1) {
                    System.out.println("Tambahan: " + listTambahan[pilihanTambahan] + " (x" + totalTambahan + ")");
                } else {
                    System.out.println("Tambahan: Tidak ada");
                }
                System.out.println("Subtotal: Rp " + (int)subtotal);
                System.out.println("Pajak (10%): Rp " + (int)pajak);
                System.out.println("Total Harga: Rp " + (int)totalHarga);
                System.out.println("--------------------------------");

                // Update kamar kosong dan reserved
                listKamarKosong[pilihanKamar] -= totalKamar;
                listKamarReserved[pilihanKamar] += totalKamar;

                System.out.print("Apakah ada tambahan kamar? (y/n): ");
                String lanjut = sc.next().toLowerCase();
                if (!lanjut.equals("y")) {
                    tambahKamarLagi = false;
                    System.out.println("--------------------------------");
                    System.out.println("TOTAL HARGA KESELURUHAN: Rp " + totalHargaKeseluruhan);
                    System.out.println("Terima kasih telah memesan!");
                    System.out.println("--------------------------------");
                }
            }
        }
    }

    public static int[] ReservasiKamar(Scanner sc) {
        int[] hasil = new int[]{-1, -1, -1};
        
        System.out.println("Pilih tipe kamar:");
        System.out.println("1. Regular Suite");
        System.out.println("2. Executive Suite");
        System.out.println("3. Family Suite");
        System.out.println("4. Royal Suite");
        System.out.println("5. Presidential Suite");
        System.out.print("Pilihan: ");
        int pilihan = sc.nextInt();
        System.out.println("--------------------------------");

        if (pilihan < 1 || pilihan > 5) {
            System.out.println("Pilihan tidak valid!");
            return hasil;
        }

        if (listKamarKosong[pilihan - 1] > 0) {
            System.out.println("Tipe Kamar: " + listSuite[pilihan - 1]);
            System.out.println("Harga Kamar: Rp " + listHargaKamar[pilihan - 1]);
            System.out.println("Kamar tersedia: " + listKamarKosong[pilihan - 1]);
            System.out.print("Total Kamar yang Dipesan: ");
            int totalKamar = sc.nextInt();
            
            if (totalKamar > listKamarKosong[pilihan - 1] || totalKamar <= 0) {
                System.out.println("Jumlah kamar tidak valid!");
                System.out.println("--------------------------------");
                return hasil;
            }

            System.out.print("Berapa malam? ");
            int hari = sc.nextInt();
            
            if (hari <= 0) {
                System.out.println("Jumlah hari tidak valid!");
                System.out.println("--------------------------------");
                return hasil;
            }

            System.out.println("--------------------------------");
            hasil[0] = pilihan - 1;
            hasil[1] = totalKamar;
            hasil[2] = hari;
            return hasil;
        } else {
            System.out.println("Maaf! Tipe kamar " + listSuite[pilihan - 1] + " sudah habis.");
            System.out.println("Silahkan pilih kamar lain.");
            System.out.println("--------------------------------");
            return hasil;
        }
    }

    public static int[] ReservasiTambahan(Scanner sc) {
        int[] hasil = new int[]{-1, 0};
        
        System.out.println("Pilih tambahan:");
        System.out.println("1. Extra Blanket (Rp 25000)");
        System.out.println("2. Extra Pillow (Rp 50000)");
        System.out.println("3. Extra Bed (Rp 100000)");
        System.out.println("4. Baby Cot (Rp 150000)");
        System.out.println("5. Tidak ada tambahan");
        System.out.print("Pilihan: ");
        int pilihanTambahan = sc.nextInt();
        System.out.println("--------------------------------");

        if (pilihanTambahan < 1 || pilihanTambahan > 5) {
            System.out.println("Pilihan tidak valid!");
            return hasil;
        }

        if (pilihanTambahan == 5) {
            System.out.println("Tidak ada tambahan dipilih.");
            return hasil;
        }

        System.out.println("Tambahan: " + listTambahan[pilihanTambahan - 1]);
        System.out.println("Harga tambahan: Rp " + listHargaTambahan[pilihanTambahan - 1]);
        System.out.print("Total tambahan yang dipesan: ");
        int totalTambahan = sc.nextInt();
        
        if (totalTambahan < 0) {
            System.out.println("Jumlah tambahan tidak valid!");
            System.out.println("--------------------------------");
            return hasil;
        }

        System.out.println("--------------------------------");
        hasil[0] = pilihanTambahan - 1;
        hasil[1] = totalTambahan;
        return hasil;
    }

    public static void KetersediaanKamar() {
        System.out.println("========== KETERSEDIAAN KAMAR ==========");
        System.out.println("Format: Kosong | Terisi | Reserved");
        System.out.println("----------------------------------------");
        
        for (int i = 0; i < listSuite.length; i++) {
            System.out.println(listSuite[i] + ": " + listKamarKosong[i] + " | " + listKamarIsi[i] + " | " + listKamarReserved[i]);
        }
        System.out.println("========================================");
    }

    public static void CekDataPenghuni() {
        System.out.println("========== DATA PENGHUNI KAMAR ==========");
        System.out.println("----------------------------------------");
        System.out.println("Kamar 101 - Regular Suite");
        System.out.println("  Penghuni: Budi Santoso");
        System.out.println("  Check-in: 10/01/2026");
        System.out.println("  Kebutuhan Khusus: Extra Bed");
        System.out.println("----------------------------------------");
        System.out.println("Kamar 201 - Executive Suite");
        System.out.println("  Penghuni: Siti Nurhaliza");
        System.out.println("  Check-in: 09/01/2026");
        System.out.println("  Kebutuhan Khusus: Extra Pillow");
        System.out.println("----------------------------------------");
        System.out.println("Kamar 301 - Family Suite");
        System.out.println("  Penghuni: Ahmad Wijaya");
        System.out.println("  Check-in: 08/01/2026");
        System.out.println("  Kebutuhan Khusus: Baby Cot");
        System.out.println("========================================");
    }

    public static void CekJadwalCheckInOut() {
        System.out.println("===== JADWAL CHECK-IN & CHECK-OUT HARI INI =====");
        System.out.println("---------------------------------------------------");
        System.out.println("CHECK-IN:");
        System.out.println("  15:00 - Kamar 105 (Regular Suite) - Nama: Ricky Febrian");
        System.out.println("  16:30 - Kamar 205 (Executive Suite) - Nama: Diana Kusuma");
        System.out.println("  17:00 - Kamar 305 (Family Suite) - Nama: Eka Putri");
        System.out.println("---------------------------------------------------");
        System.out.println("CHECK-OUT:");
        System.out.println("  10:00 - Kamar 101 (Regular Suite) - Nama: Budi Santoso");
        System.out.println("  11:30 - Kamar 201 (Executive Suite) - Nama: Siti Nurhaliza");
        System.out.println("===================================================");
    }

    public static void PenyewaanBarangTambahan(Scanner sc) {
        System.out.println("========== PENYEWAAN BARANG TAMBAHAN ==========");
        System.out.println("Pilih barang yang ingin disewa:");
        System.out.println("1. Extra Blanket - Rp 25000/malam");
        System.out.println("2. Extra Pillow - Rp 50000/malam");
        System.out.println("3. Extra Bed - Rp 100000/malam");
        System.out.println("4. Baby Cot - Rp 150000/malam");
        System.out.print("Pilihan: ");
        int pilihan = sc.nextInt();
        System.out.println("--------------------------------");
        
        if (pilihan < 1 || pilihan > 4) {
            System.out.println("Pilihan tidak valid!");
            return;
        }
        
        System.out.println("Barang: " + listTambahan[pilihan - 1]);
        System.out.println("Harga: Rp " + listHargaTambahan[pilihan - 1] + "/malam");
        System.out.print("Berapa malam: ");
        int malam = sc.nextInt();
        
        if (malam <= 0) {
            System.out.println("Jumlah malam tidak valid!");
            return;
        }
        
        int totalHarga = listHargaTambahan[pilihan - 1] * malam;
        System.out.println("--------------------------------");
        System.out.println("TOTAL BIAYA: Rp " + totalHarga);
        System.out.println("Penyewaan barang berhasil dicatat!");
        System.out.println("================================");
    }
}
