public class Mobil extends Kendaraan {
    
    public Mobil(int roda) {
        super(roda);
    }

    @Override
    public void bergerak() {
        System.out.println("Mobil bergerak");
    }

    @Override
    public void berhenti() {
        System.out.println("Mobil berhenti");
    }
}
