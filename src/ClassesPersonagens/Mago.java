package ClassesPersonagens;
import base.Personagem;

public class Mago extends Personagem{
    int forca;
    int destreza;
    int inteligencia;
    String habilidadePassiva;

    public Mago(){
        super(15,30);

        this.forca = 15;
        this.destreza = 8;
        this.inteligencia = 5;
        this.habilidadePassiva = "Ataque magia negra"; /*O ataque é baseado no valor ataque basico + 10% da vida do alvo*/
    }

    /*Ataque magia negra*/
    public void AtkMagiaNegra(Personagem atacante, Personagem alvo){
        System.out.println("Ataque Basico");
        int dano = forca;
        alvo.receberDano(dano);
    }

}

