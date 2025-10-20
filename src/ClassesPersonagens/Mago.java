package ClassesPersonagens;

import base.Arma;
import base.Personagem;

public class Mago extends Personagem {
     int destreza;
     int inteligencia;
     String habilidadePassiva;
     int forca;
     Arma armaEquipada;

    public Mago(String nome) {
        super(nome, 70, 150);
        this.forca = 5;
        this.destreza = 7;
        this.inteligencia = 18;
        this.habilidadePassiva = "Regeneração de Mana";
    }

    public void atkMagiaNegra(Personagem alvo) {
        int dano = forca + (int)(alvo.getVida() * 0.1);
        System.out.println(getNome() + " usa Magia Negra causando " + dano + " de dano!");
        alvo.receberDano(dano);
    }

    @Override
    public void atacar(Personagem alvo) {
        if (armaEquipada == null) {
            System.out.println(getNome() + " não tem uma arma equipada!");
            return;
        }
        // Gasto de mana no ataque mágico
        if (getMana() < 10) {
            System.out.println(getNome() + " não tem mana suficiente!");
            return;
        }
        int i =10;
        setMana(getMana() - i);
        armaEquipada.atacar(this, alvo);
    }
}
