// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import java.util.ArrayList;
import java.util.List;

/**
 * Lo spettatore che scrive la cronaca di una partita: una riga per ogni mossa, e una riga in più
 * quando la mossa vince un tris piccolo o fa finire la partita. Le righe, nell'ordine:
 *   «X 1 1 0 2»                    la mossa: il segno, poi rigaGrande, colonnaGrande, riga, colonna;
 *   «X vince il tris piccolo 1 1»  se con quella mossa X ha vinto il tris piccolo (1, 1);
 *   «X vince la partita»           se con quella mossa X ha vinto la partita;
 *   «Pari»                         se con quella mossa la partita è finita e nessuno l'ha vinta.
 * Gli spazi sono uno solo, nessuno spazio in fondo.
 */
public class Cronaca implements Spettatore {
    // scrivete qui i campi che vi servono
    private UltimateTris partita;
    private List<String> storico = new ArrayList<>();

    /** Una cronaca ancora vuota della partita. Per scriverla va aggiunta come spettatore della stessa partita. */
    public Cronaca(UltimateTris partita) {
        this.partita = partita;
    }

    @Override
    public void mossaFatta(Mossa mossa, Segno segno) {
        StringBuilder pMossa = new StringBuilder();
        pMossa.append(segno.toString());
        pMossa.append(" ");
        pMossa.append(mossa.rigaGrande());
        pMossa.append(" ");
        pMossa.append(mossa.colonnaGrande());
        pMossa.append(" ");
        pMossa.append(mossa.riga());
        pMossa.append(" ");
        pMossa.append(mossa.colonna());

        this.storico.add(pMossa.toString());

        Segno vincitorePiccolo = this.partita.getVincitore(mossa.rigaGrande(), mossa.colonnaGrande());

        if (vincitorePiccolo != null) {
            StringBuilder pVittoriaPiccolo = new StringBuilder();
            pVittoriaPiccolo.append(vincitorePiccolo.toString());
            pVittoriaPiccolo.append(" vince il tris piccolo ");
            pVittoriaPiccolo.append(mossa.rigaGrande());
            pVittoriaPiccolo.append(" ");
            pVittoriaPiccolo.append(mossa.colonnaGrande());

            this.storico.add(pVittoriaPiccolo.toString());
        }

        Segno vincitore = this.partita.getVincitore();

        if (vincitore != null) {
            StringBuilder pVittoria = new StringBuilder();
            pVittoria.append(vincitore.toString());
            pVittoria.append(" vince la partita");

            this.storico.add(pVittoria.toString());
        }

        if (this.partita.isFinita() && vincitore == null) {
            this.storico.add("Pari");
        }
    }

    /** Le righe scritte fin qui, in una lista nuova: cambiarla non cambia la cronaca. */
    public List<String> getRighe() {
        return List.copyOf(this.storico);
    }
}
