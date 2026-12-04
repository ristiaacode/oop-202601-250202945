package id.ac.upb.asetpinjam.denda;

import id.ac.upb.asetpinjam.kontrak.AturanDenda;
import id.ac.upb.asetpinjam.model.Aset;

/**
 * Minggu 5: denda yang makin berat bila makin lama terlambat.
 *
 * <p>Rumus progresifnya KEPUTUSAN ANDA (catat di docs/asumsi.md). Syarat minimal yang diuji:
 * 0 hari = 0; tidak pernah lebih murah dari DendaFlat; tidak pernah turun saat hari bertambah.
 */
public class DendaProgresif implements AturanDenda {

    @Override
    public long hitung(Aset aset, int hariTerlambat) {
        if (aset == null) {
            throw new IllegalArgumentException("Aset tidak boleh null");
        }
        if (hariTerlambat < 0) {
            throw new IllegalArgumentException("Hari terlambat tidak boleh negatif");
        }
        if (hariTerlambat == 0) {
            return 0L;
        }

        long flat = aset.hitungDenda(hariTerlambat);
        // Tambahan progresif meningkat seiring hariTerlambat (menggunakan Math.multiplyExact / Math.addExact untuk keamanan overflow)
        long tambahan = Math.multiplyExact(flat, (long) hariTerlambat) / 10L;
        return Math.addExact(flat, tambahan);
    }
}
