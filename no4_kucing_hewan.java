package tugas_pert9;
class Hewan {
    
    String nama;

    public void makan() {
        System.out.println("Nyam nyam... " + nama + " lagi makan");
    }
}

class Kucing extends Hewan {
    public String display() {
        return nama; 
    }
}

public class no4_kucing_hewan {
        public static void main(String[] args) {
      
        Kucing miaw = new Kucing();

        miaw.nama = "Tom";

        miaw.makan();

        String namaHewan = miaw.display();
        System.out.println("Nama kucing ini adalah : " + namaHewan);

    }
}
