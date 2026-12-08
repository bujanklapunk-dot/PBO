public enum StatusBooking {
    Dipesan,
    Dibatalkan,
    Dikonfirmasi,
    Sesifoto,
    Editing,
    Selesai
}

interface Payable{
    double HitungTotalharga();
}