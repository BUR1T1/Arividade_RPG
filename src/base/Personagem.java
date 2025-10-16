package base;
import base.Arma;

public class Personagem {
    String nome;
    int vida;
    int mana;
    int forca;
    Arma armaEquipada;


    public Personagem(String nome, int vida, int mana){
        this.nome = nome;
        this.vida = vida;
        this.mana = mana;
    }

    public void equiparArma(Arma arma) {
        this.armaEquipada = arma;
        System.out.println(nome + " equipou " + arma.getNome());
    }


    public void personagemAtaca(Personagem alvo) {
        if (armaEquipada == null) {
            System.out.println(nome + " não tem uma arma equipada!");
            return;
        }
        armaEquipada.atacar(this,alvo);
    }

    public void receberDano(int dano) {
        vida -= dano;
        if (vida < 0) vida = 0;
        System.out.println(nome + " recebeu " + dano + " de dano. Vida atual: " + vida);
    }



    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getForca() {
        return forca;
    }

    public void setForca(int forca) {
        this.forca = forca;
    }

}

