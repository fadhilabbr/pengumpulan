public class Motor extends Kendaraan {
    
    public Motor(int roda) {
        super(roda);
    }

    @Override
    public void bergerak() {
        System.out.println("Motor bergerak dengan cepat");
    }

    @Override
    public void berhenti() {
        System.out.println("Motor berhenti");
    }
}
