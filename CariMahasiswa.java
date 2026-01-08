public class CariMahasiswa {

    public static void main(String[] args) {

        // Data NIM dan Nama Mahasiswa
        String[] nim = {"20250040150", "20250040014", "20250040099", "20250040113", "20250040004"};
        String[] nama = {"Nasa", "Adinda", "Airin", "Nadia", "Naysila"};

        // Nama yang dicari
        String cariNama = "Nasa";

        int posisi = -1;
        int jumlahPerbandingan = 0;
        boolean ditemukan = false;

        // Proses Linear Search
        for (int i = 0; i < nama.length; i++) {
            jumlahPerbandingan++;

            if (nama[i].equalsIgnoreCase(cariNama)) {
                ditemukan = true;
                posisi = i;
                break;
            }
        }

        // Output hasil
        if (ditemukan) {
            System.out.println("Mahasiswa ditemukan");
            System.out.println("NIM   : " + nim[posisi]);
            System.out.println("Nama  : " + nama[posisi]);
            System.out.println("Posisi indeks : " + posisi);
        } else {
            System.out.println("Mahasiswa tidak ditemukan");
        }

        System.out.println("Jumlah perbandingan pencarian : " + jumlahPerbandingan);
    }
}
