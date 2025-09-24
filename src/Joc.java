import domini.Carta;
import domini.LlistaGenericaSenseRepetits;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Joc {

    private static final Scanner sc = new Scanner(System.in);
    private LlistaGenericaSenseRepetits<Carta> jugador1, jugador2;
    private LlistaGenericaSenseRepetits<String> rondes;

    public Joc(String fitxerJugador1, String fitxerJugador2){
        jugador1 = new LlistaGenericaSenseRepetits<Carta> ( fitxerJugador1 );
        jugador1.afegirDesdeFitxer(Carta.class);

        jugador2 = new LlistaGenericaSenseRepetits<Carta> ( fitxerJugador2 );
        jugador2.afegirDesdeFitxer(Carta.class);

        rondes = new LlistaGenericaSenseRepetits<>("rondes_"+LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")));
    }
    public Joc(String fitxerRondes){
        jugador1 = null;
        jugador2 = null;
        rondes = new LlistaGenericaSenseRepetits<>(fitxerRondes);
        rondes.afegirDesdeFitxer(String.class);
        System.out.println(rondes);
    }

    public static void main(String[] args) throws Exception {
        Joc j;
        int index = llegirEnter("Estimada persona, selecciona un mode de joc:\n 0 - Nova partida\n 1 - Reproduir partida\n", 0, 1);
        switch (index){
            case 0:
                String fitxerJugador1 = llegirText("Nom del fitxer del primer jugador: ");
                String fitxerJugador2 = llegirText("Nom del fitxer del segon jugador: ");
                j = new Joc(fitxerJugador1,fitxerJugador2);
                j.combat();
                break;
            case 1:
                String partida = llegirText("Nom del fitxer de la partida: ");
                j = new Joc(partida);
                break;
            default:
                System.err.println("Error que no hauria de passar...");
        }
    }

    private static int llegirEnter(String missatge, int min, int max) {
        int num = Integer.MIN_VALUE;
        System.out.print(missatge);
        while (num < min || num > max) {
            try {
                num = Integer.parseInt(sc.nextLine().trim());
                if( num >= min && num <= max) return num;
                System.out.printf("Introdueix un nombre enter entre [%d,%d].", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Introdueix un nombre enter.");
            }
        }
        return num;
    }

    private static String llegirText(String missatge) {
        System.out.print(missatge);
        return sc.nextLine().trim();
    }

    private void combat(){
        String ronda;
        Carta atacant, victima;
        int rondaNum = 1;
        while( jugador1.getsize() > 0 && jugador2.getsize() > 0){
            boolean tornJugador1 = rondaNum % 2 == 1;
            // Cada jugador esull una carta
            atacant = escollirCarta(tornJugador1 ? jugador1 : jugador2);
            victima = escollirCarta(tornJugador1 ? jugador2 : jugador1);
            ronda = descriureRonda(rondaNum, tornJugador1, atacant, victima);

            // combat
            combat(atacant,victima);

            // Eliminem cartes mortes
            if (!victima.estaViva() && eliminarCarta(victima, tornJugador1 ? jugador2 : jugador1)) {
                ronda += ", guanya " + (tornJugador1 ? jugador1.getNomLlistat() : jugador2.getNomLlistat());
            }
            if (!atacant.estaViva() && eliminarCarta(atacant, tornJugador1 ? jugador1 : jugador2)) {
                ronda += ", guanya " + (tornJugador1 ? jugador2.getNomLlistat() : jugador1.getNomLlistat());
            }

            rondes.afegirElement(ronda);
            rondaNum ++;
        }
        // mostrem guanyador
        if( jugador1.getsize() > 0 ) System.out.println("\n*** " +jugador1.getNomLlistat() + " guanya!");
        else if( jugador2.getsize() > 0 ) System.out.println("\n*** " +jugador2.getNomLlistat() + " guanya!");

        rondes.guardarAFitxer();
    }

    private Carta escollirCarta(LlistaGenericaSenseRepetits<Carta> jugador){
        System.out.println(jugador);
        int index = llegirEnter("*** Escull una carta, cal introduir un enter: ", 0, jugador.getsize());
        return jugador.getElement(index);
    }
    private String descriureRonda(int rondaNum, boolean tornJugador1, Carta atacant, Carta victima) {
        String jAtac = tornJugador1 ? jugador1.getNomLlistat() : jugador2.getNomLlistat();
        String jDef = tornJugador1 ? jugador2.getNomLlistat() : jugador1.getNomLlistat();
        return "Ronda " + rondaNum + ": jugador " + jAtac + " ataca amb " + atacant.getNom()
                + " es defensa el jugador " + jDef + " amb " + victima.getNom();
    }
    private boolean eliminarCarta(Carta carta, LlistaGenericaSenseRepetits<Carta> jugador) {
        if (jugador.eliminarElement(carta)) {
            System.out.println(jugador.getNomLlistat() + " perd la carta " + carta.getNom());
            return true;
        }
        return false;
    }

    private void combat( Carta atacant, Carta victima){
        // TODO: implementa un mètode recursiu
        // atacant fa dany a la víctima
        // si la víctima segueix amb vida invoca al mateix mètode on la víctima serà qui ataca.
    }
}
