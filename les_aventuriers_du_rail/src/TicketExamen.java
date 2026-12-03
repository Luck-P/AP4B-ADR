package fr.utbm.ap4b.model;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/**
 * Représente un objectif d'examen reliant deux matières (équivalent d'un Ticket).
 */
public class TicketExamen {
    private final LieuMatiere depart;
    private final LieuMatiere arrivee;
    private final int points;
    private boolean estRealise;

    public TicketExamen(LieuMatiere depart, LieuMatiere arrivee, int points) {
        this.depart = depart;
        this.arrivee = arrivee;
        this.points = points;
        this.estRealise = false;
    }

    public LieuMatiere getDepart() { return depart; }
    public LieuMatiere getArrivee() { return arrivee; }
    public int getPoints() { return points; }
    public boolean isEstRealise() { return estRealise; }
    public void setEstRealise(boolean estRealise) { this.estRealise = estRealise; }

    /**
     * Vérifie par parcours en largeur (BFS) si les sessions d'un étudiant relient depart et arrivee.
     */
    public boolean verifierValidation(List<RouteSession> sessionsEtudiant) {
        if (depart.equals(arrivee)) {
            this.estRealise = true;
            return true;
        }
        Set<LieuMatiere> visites = new HashSet<>();
        Queue<LieuMatiere> file = new ArrayDeque<>();
        visites.add(depart);
        file.add(depart);

        while (!file.isEmpty()) {
            LieuMatiere courant = file.poll();
            for (RouteSession session : sessionsEtudiant) {
                LieuMatiere voisin = null;
                if (session.getDepart().equals(courant)) {
                    voisin = session.getArrivee();
                } else if (session.getArrivee().equals(courant)) {
                    voisin = session.getDepart();
                }
                if (voisin != null && !visites.contains(voisin)) {
                    if (voisin.equals(arrivee)) {
                        this.estRealise = true;
                        return true;
                    }
                    visites.add(voisin);
                    file.add(voisin);
                }
            }
        }
        this.estRealise = false;
        return false;
    }
}
