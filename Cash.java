public class Cash extends Payment {
    private float cashTendered;

    public Cash(float amount, float cashTendered) {
        super(amount);
        this.cashTendered = cashTendered;
    }

    @Override
    public boolean authorized() {
        if (cashTendered >= amount) {
            System.out.println("Pembayaran berhasil");
            System.out.println("Jumlah bayar: Rp " + amount);
            System.out.println("Jumlah uang: Rp " + cashTendered);
            System.out.println("Kembalian: Rp " + (cashTendered - amount));
            return true;
        } else {
            System.out.println("Pembayaran Cash gagal - uang tidak cukup");
            return false;
        }
    }

    public float getCashTendered() {
        return cashTendered;
    }

    public void setCashTendered(float cashTendered) {
        this.cashTendered = cashTendered;
    }
}
