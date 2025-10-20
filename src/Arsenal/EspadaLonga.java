package arsenal;

import base.Arma;
import base.Personagem;

public class EspadaLonga implements Arma {

    private final int danoBase = 15;

    @Override
    public void atacar(Personagem atacante, Personagem alvo) {
        int dano = danoBase + atacante.getForca();
        System.out.println(atacante.getNome() + " ataca com Espada Longa causando " + dano + " de dano!");
        alvo.receberDano(dano);
    }

    @Override
    public String getNome() {
        return "Espada Longa";
    }

    @Override
    public int getCustoMana() {
        return 0;
    }
}
