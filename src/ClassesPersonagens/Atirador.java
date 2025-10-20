package ClassesPersonagens;

import base.Personagem;

public class Atirador extends Personagem {

    int forca;
    int destreza;
    int inteligencia;
    String habilidadePassiva;

    public Atirador(){
        super(null,100,30);
        this.forca = 50;
        this.destreza = 10;
        this.inteligencia =32;
        this.habilidadePassiva = "Aceto critico";
    }
}
