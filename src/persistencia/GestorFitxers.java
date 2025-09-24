package persistencia;

import domini.Carta;
import domini.LlistaGenericaSenseRepetits;

import java.io.*;

public class GestorFitxers {

    /*** IMPORTANT: cal que tots els fitxers estiguin a la carpeta Files del projecte ***/

    public static void guardar(LlistaGenericaSenseRepetits generic) {
        // TODO: Desa tot el contingut d'una llista genèrica en un fitxer TXT.
        // El fitxer s’ha d’anomenar igual que el nom del llistat ("Files/" + nomLlistat + ".txt")
    }

    /* NO MODIFICAR: Segons el tipus de contingut invoca un dels dos mètodes: carregarRondes o carregarCartes
     * Exemples d'invocació des de la classe Joc:
     * jugador.afegirDesdeFitxer(Carta.class);
     * rondes.afegirDesdeFitxer(String.class);
     */
    public static <E> void carregar(LlistaGenericaSenseRepetits<E> generic, Class<E> tipus) {
        if (tipus == String.class) {
            carregarRondes((LlistaGenericaSenseRepetits<String>)generic);
        } else if (tipus == Carta.class) {
            carregarCartes((LlistaGenericaSenseRepetits<Carta>)generic);
        }
    }

    /* TODO: Llegeix un fitxer TXT amb les rondes i omple l'objecte del paràmetre d'entrada.
     * Format del fitxer (amb capçalera): index - textAGuardar
     * Utilitzeu l'exemple que trobaràs a pathFile = Files/rondes_20250922_165600.txt
     */
    private static void carregarRondes(LlistaGenericaSenseRepetits<String> rondes) {

    }
    /* TODO: Llegeix un fitxer TXT amb les cartes i omple l'objecte del paràmetre d'entrada.
     * Format del fitxer (sense capçalera): Nom,Atac,Vida
     * Utilitzeu l'exemple jugadorFoc i definiu pathFile = Files/jugadorFoc.txt
     */
    private static void carregarCartes(LlistaGenericaSenseRepetits<Carta> jugador) {

    }

}
