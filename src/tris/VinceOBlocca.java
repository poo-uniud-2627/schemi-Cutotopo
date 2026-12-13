// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import java.util.ArrayList;
import java.util.List;

import griglia.Griglia;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    private boolean vinceTrisPiccolo(UltimateTris partita, Mossa m, Segno segno) {
        Griglia<Segno> griglia = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno v = partita.get(m.rigaGrande(), m.colonnaGrande(), r, c);
                if (v != null) {
                    griglia.metti(r, c, v);
                }
            }
        }

        griglia.metti(m.riga(), m.colonna(), segno);

        return griglia.tris() == segno;
    }

    private boolean vincePartita(UltimateTris partita, Mossa m, Segno segno) {
        if (!vinceTrisPiccolo(partita, m, segno)) {
            return false;
        }

        Griglia<Segno> griglia = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno v = partita.getVincitore(r, c);
                if (v != null) {
                    griglia.metti(r, c, v);
                }
            }
        }

        griglia.metti(m.rigaGrande(), m.colonnaGrande(), segno);

        return griglia.tris() == segno;
    }

    @Override
    public Mossa scegli(UltimateTris partita) {
        List<Mossa> valide = new ArrayList<>();

        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)) valide.add(new Mossa(rg, cg, r, c));
                    }
                }
            }
        }

        Segno turno = partita.getTurno();
        for (Mossa m : valide) {
            if (vincePartita(partita, m, turno)) {
                return m;
            }
        }
        for (Mossa m : valide) {
            if (vinceTrisPiccolo(partita, m, turno)) {
                return m;
            }
        }

        Segno altro = turno.altro();
        for (Mossa m : valide) {
            if (vinceTrisPiccolo(partita, m, altro)) {
                return m;
            }
        }

        if (!valide.isEmpty()) {
            return valide.get(0);
        }
        
        throw new IllegalStateException("impossibile muovere");
    }
}
