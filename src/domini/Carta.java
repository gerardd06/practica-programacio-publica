package domini; //prova commit 2

public class Carta {
    // --- Atributs ---
    private final String nom;
    private int danyAtac;
    private final int puntsVidaMax;
    private int puntsVidaActual;

    // --- Constructor ---
    public Carta(String nom, int danyAtac, int puntsVidaMax) {
        this.nom = nom;
        this.danyAtac = danyAtac;
        this.puntsVidaMax = puntsVidaMax;
        this.puntsVidaActual = puntsVidaMax; // comença amb la vida al màxim
    }

    // --- Getters i setters ---
    public String getNom() {
        return nom;
    }

    public int getDanyAtac() {
        return danyAtac;
    }

    public void setDanyAtac(int danyAtac) {
        this.danyAtac = danyAtac;
    }

    public int getPuntsVidaActual() {
        return puntsVidaActual;
    }

    public void setPuntsVidaActual(int puntsVidaActual) {
        this.puntsVidaActual = Math.max(0, Math.min(puntsVidaActual, puntsVidaMax));
    }

    // --- Mètodes de comportament ---
    // Resta punts de vida a la carta
    public void rebreDany(int dany) {
        this.setPuntsVidaActual( this.puntsVidaActual - dany);
    }

    // Retorna true si la carta encara té vida >0
    public boolean estaViva() {
        return this.puntsVidaActual > 0;
    }

    @Override
    public boolean equals(Object obj) {
        // TODO: Sobreescriure el mètode equals per evitar cartes repetides al llistat
        // cal comparar el nom de dues cartes
        // aquest mètode s'invocarà de forma automàtica des del contains
        // control de nul·litat
        if (obj == null) return false;

        // control de tipus
        if (!(obj instanceof Carta)) return false;

        //comparació pel nom
        return this.nom.equals(((Carta) obj).nom);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(nom);
    }

    @Override
    public String toString() {
        return String.format("%s - Atac: %d, Vida: %d/%d",
                nom, danyAtac, puntsVidaActual, puntsVidaMax );
    }
}
