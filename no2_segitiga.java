package tugas_pert9;
class IsiSegitiga {
    protected double alas;
    protected double tinggi;
}

class Segitiga extends IsiSegitiga {
    
    public void ukur (double a, double t) {  
        this.alas = a;
        this.tinggi = t;
    }

    public void hitungTampilLuas() {
        double luas = 0.5 * alas * tinggi;
        System.out.println("Alas\t\t: " + alas);
        System.out.println("Tinggi\t\t: " + tinggi);
        System.out.println("Luas Segitiga\t: " + luas);
    }
}
public class no2_segitiga {
    public static void main(String[] args) {
    
        Segitiga sgt1 = new Segitiga();
        
        sgt1.ukur(10, 5);
 
        sgt1.hitungTampilLuas();
    }
}
