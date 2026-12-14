package fr.utbm.ap4b.model;

/**
 * Carte de ressource d'étude (équivalent d'une Carte Wagon).
 */
public class CarteRessource {
    private final CouleurRessource couleurRessource;

    public CarteRessource(CouleurRessource couleurRessource) {
        this.couleurRessource = couleurRessource;
    }

    public CouleurRessource getCouleurRessource() {
        return couleurRessource;
    }

    public boolean estJoker() {
        return this.couleurRessource == CouleurRessource.COUP_DE_GENIE;
    }
}
