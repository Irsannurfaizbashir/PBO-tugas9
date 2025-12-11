package tugas_pert9;
class Produk {
    String judul;
    String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}
class Komik extends Produk {
  
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    public void getInfoProduk() {
        System.out.println("Info Komik -> Judul: " + judul + ", Penulis : " + penulis);
    }
}

class Games extends Produk {
   
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    public void getInfoProduk() {
        System.out.println("Info Game  -> Judul: " + judul + ", Pembuat : " + penulis);
    }
}

public class no5_produk {
    public static void main(String[] args) {
      
        Komik aot = new Komik("Attack on Titan", "Hajime Isayama");
        Games gta = new Games("Grand Theft Auto", "Rockstar");

        aot.getInfoProduk();
        gta.getInfoProduk();
    }
}
