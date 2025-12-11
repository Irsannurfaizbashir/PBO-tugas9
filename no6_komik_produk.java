package tugas_pert9;
class ProdukNo6 {
    String judul;
    String penulis;

    // Constructor Induk
    public ProdukNo6(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class KomikNo6 extends ProdukNo6 {
 
    int jumlahHalaman; 

    public KomikNo6(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);         
        this.jumlahHalaman = jumlahHalaman; 
    }

    public void getInfoProduk() {
        System.out.println("--- Info Komik ---");
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
        System.out.println("Halaman : " + jumlahHalaman + " lembar");
        System.out.println(""); 
    }
}

class GamesNo6 extends ProdukNo6 {

    int waktuMain; 

    public GamesNo6(int waktuMain, String judul, String penulis) {
        super(judul, penulis);   
        this.waktuMain = waktuMain; 
    }

    public void getInfoProduk() {
        System.out.println("--- Info Game ---");
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
        System.out.println("Waktu   : " + waktuMain + " jam Gameplay");
        System.out.println(""); 
    }
}
public class no6_komik_produk {
     public static void main(String[] args) {
        
        KomikNo6 narutoKomik = new KomikNo6(500, "Naruto Shipudden", "Masashi Kishimoto");

        GamesNo6 narutoGames = new GamesNo6(80, "Naruto : Ultimate Ninja Storm 4", "BANDAI NAMCO Entertainment");;

        // Menampilkan Info
        narutoKomik.getInfoProduk();
        narutoGames.getInfoProduk();
    }
}
