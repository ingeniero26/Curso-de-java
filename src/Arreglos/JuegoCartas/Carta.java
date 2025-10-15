
package Arreglos.JuegoCartas;


public class Carta {
    private String cara;
    private String palo;

    public Carta(String caraCarta, String paloCarta) {
        this.cara = caraCarta;
        this.palo = paloCarta;
    }

    @Override
    public String toString() {
        return cara + " de "+ palo;
    }
    
    
    
}
