package tugas_pert9;
class Kubus {
    
    private double sisi;

    public void setSisi(double s) {
        this.sisi = s;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}
public class no3_kubus {
    public static void main(String[] args) {
        Kubus kubus1 = new Kubus();
        
        kubus1.setSisi(4); 

        System.out.println("Volume Kubus adalah : " + kubus1.hitungVolume());
    }
}
