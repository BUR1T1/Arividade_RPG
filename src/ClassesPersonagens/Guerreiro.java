package ClassesPersonagens;


import base.Personagem;

public class Guerreiro extends Personagem {


    int forca;
     int destreza;
     int inteligencia;
     String habilidadePassiva;

    public Guerreiro(String nome) {
        super(null,50,15);

        this.forca = 15;
        this.destreza = 8;
        this.inteligencia = 5;
        this.habilidadePassiva = "Pele Dura"; // Reduz dano recebido em 20%
    }

    @Override
    public void receberDano(int dano) {
        int danoReduzido = (int)(dano * 0.8);
        super.receberDano(danoReduzido);
        System.out.println(getNome() + " resistiu parte do dano com Pele Dura!");
    }


    // Getters (opcional)
    public int getForca() {
        return forca;
    }

    public int getDestreza() {
        return destreza;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public String getHabilidadePassiva() {
        return habilidadePassiva;
    }
}
