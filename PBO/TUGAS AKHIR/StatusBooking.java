public enum StatusBooking {
    Dipesan,
    Dibatalkan,
    Dikonfirmasi,
    Sesifoto,
    Editing,
    Selesai;

    /** Status berikutnya pada alur normal. Selesai dan Dibatalkan tidak berubah lagi. */
    public StatusBooking berikutnya() {
        switch (this) {
            case Dipesan:      return Dikonfirmasi;
            case Dikonfirmasi: return Sesifoto;
            case Sesifoto:     return Editing;
            case Editing:      return Selesai;
            default:           return this;
        }
    }
}
