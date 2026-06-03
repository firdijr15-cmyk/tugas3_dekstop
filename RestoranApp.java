import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

// ================= ABSTRACT =================
abstract class MenuItem {
    private final String nama;
    private final double harga;
    private final String kategori;

    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public String getKategori() { return kategori; }

    public abstract void tampilMenu();
}

// ================= MAKANAN =================
class Makanan extends MenuItem {
    private final String jenis;

    public Makanan(String nama, double harga, String jenis) {
        super(nama, harga, "Makanan");
        this.jenis = jenis;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[Makanan] " + getNama() +
                " | " + jenis +
                " | Rp" + getHarga());
    }
}

// ================= MINUMAN =================
class Minuman extends MenuItem {
    private final String jenis;

    public Minuman(String nama, double harga, String jenis) {
        super(nama, harga, "Minuman");
        this.jenis = jenis;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[Minuman] " + getNama() +
                " | " + jenis +
                " | Rp" + getHarga());
    }
}

// ================= DISKON (GLOBAL) =================
class Diskon {
    private final double persen;

    public Diskon(double persen) {
        this.persen = persen;
    }

    public double getPersen() {
        return persen;
    }
}

// ================= MENU =================
class Menu {
    private final ArrayList<MenuItem> list = new ArrayList<>();

    public void tambah(MenuItem item) {
        list.add(item);
    }

    public void tampil() {
        if (list.isEmpty()) {
            System.out.println("Menu kosong");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            System.out.print((i + 1) + ". ");
            list.get(i).tampilMenu();
        }
    }

    public MenuItem get(int index) {
        if (index < 0 || index >= list.size()) return null;
        return list.get(index);
    }

    public void simpan() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("menu.txt"))) {
            for (MenuItem m : list) {
                pw.println(m.getNama() + "," + m.getKategori() + "," + m.getHarga());
            }
            System.out.println("Menu berhasil disimpan");
        } catch (IOException e) {
            System.out.println("Gagal simpan menu");
        }
    }
}

// ================= PESANAN =================
class Pesanan {
    private final ArrayList<MenuItem> list = new ArrayList<>();
    private Diskon diskon; // FIX: diskon global

    public void setDiskon(Diskon d) {
        this.diskon = d;
    }

    public void tambah(MenuItem item) {
        list.add(item);
    }

    public double total() {
        double total = 0;

        for (MenuItem m : list) {
            total += m.getHarga();
        }

        if (diskon != null) {
            total = total - (total * diskon.getPersen() / 100);
        }

        return total;
    }

    public void struk() {
    System.out.println("\n===== STRUK =====");

    if (list.isEmpty()) {
        System.out.println("Belum ada pesanan");
        return;
    }

    double subtotal = 0;

    for (MenuItem m : list) {
        System.out.println("- " + m.getNama() + " | Rp" + m.getHarga());
        subtotal += m.getHarga();
    }

    System.out.println("-----------------");
    System.out.println("Subtotal: Rp" + subtotal);

    if (diskon != null) {
        double potongan = subtotal * diskon.getPersen() / 100;
        System.out.println("Diskon: " + diskon.getPersen() + "% (-Rp" + potongan + ")");
        System.out.println("Total: Rp" + (subtotal - potongan));
    } else {
        System.out.println("Total: Rp" + subtotal);
    }
}

    public void simpanStruk() {
    try (PrintWriter pw = new PrintWriter(new FileWriter("struk.txt"))) {

        pw.println("===== STRUK =====");

        double subtotal = 0;

        for (MenuItem m : list) {
            pw.println(m.getNama() + " | Rp" + m.getHarga());
            subtotal += m.getHarga();
        }

        pw.println("-----------------");
        pw.println("Subtotal: Rp" + subtotal);

        if (diskon != null) {
            double potongan = subtotal * diskon.getPersen() / 100;
            pw.println("Diskon: " + diskon.getPersen() + "% (-Rp" + potongan + ")");
            pw.println("Total: Rp" + (subtotal - potongan));
        } else {
            pw.println("Total: Rp" + subtotal);
        }

        System.out.println("Struk berhasil disimpan");

    } catch (IOException e) {
        System.out.println("Gagal simpan struk");
    }
}
}

// ================= MAIN =================
public class RestoranApp {

        @SuppressWarnings("resource")
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Menu menu = new Menu();
        Pesanan pesanan = new Pesanan();

        // DATA AWAL
        menu.tambah(new Makanan("Nasi Goreng", 20000, "Pedas"));
        menu.tambah(new Minuman("Es Teh", 5000, "Dingin"));

        int pilih;

        do {
            System.out.println("\n=== RESTORAN ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Lihat Menu");
            System.out.println("3. Pesan");
            System.out.println("4. Set Diskon");
            System.out.println("5. Struk");
            System.out.println("6. Simpan Menu");
            System.out.println("7. Simpan Struk");
            System.out.println("8. Keluar");
            System.out.print("Pilih: ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

            case 1 -> {
                System.out.print("Nama: ");
                String nama = input.nextLine();

                System.out.print("Harga: ");
                double harga = input.nextDouble();
                input.nextLine();

                System.out.print("Jenis (Makanan/Minuman): ");
                String jenis = input.nextLine();

                if (jenis.equalsIgnoreCase("Makanan")) {
                    menu.tambah(new Makanan(nama, harga, "Umum"));
                } else {
                    menu.tambah(new Minuman(nama, harga, "Umum"));
                }
            }

            case 2 -> menu.tampil();

            case 3 -> {
                menu.tampil();
                System.out.print("Pilih nomor: ");
                int no = input.nextInt();

                MenuItem item = menu.get(no - 1);

                if (item != null) {
                    pesanan.tambah(item);
                    System.out.println("Ditambahkan");
                } else {
                    System.out.println("Menu tidak ditemukan");
                }
            }

            case 4 -> {
            System.out.print("Masukkan diskon (%): ");
            double persen = input.nextDouble();
            input.nextLine();

            pesanan.setDiskon(new Diskon(persen));
            System.out.println("Diskon berhasil diset: " + persen + "%");
            }

            case 5 -> menu.simpan();

            case 6 -> pesanan.simpanStruk();

            case 7 -> System.out.println("Selesai");
        }

        } while (pilih != 8);

        
    }
}