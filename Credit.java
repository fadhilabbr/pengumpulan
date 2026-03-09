public class Credit extends Payment {
    private String creditNumber;

    public Credit(float amount, String creditNumber) {
        super(amount);
        this.creditNumber = creditNumber;
    }

    @Override
    public boolean authorized() {
        if (creditNumber != null && creditNumber.length() == 16 && creditNumber.matches("\\d+")) {
            System.out.println("Pembayaran Credit berhasil");
            System.out.println("No Kartu: " + creditNumber.substring(0, 4) + " **** **** " + creditNumber.substring(12));
            System.out.println("Jumlah bayar: Rp " + amount);
            return true;
        } else {
            System.out.println("Pembayaran Credit gagal - No kartu tidak valid (harus 16 digit)");
            return false;
        }
    }

    public String getCreditNumber() {
        return creditNumber;
    }

    public void setCreditNumber(String creditNumber) {
        this.creditNumber = creditNumber;
    }
}
