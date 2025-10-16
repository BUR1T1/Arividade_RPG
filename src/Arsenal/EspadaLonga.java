package Arsenal;

import base.Arma;
import base.Personagem;

public class EspadaLonga implements Arma {
    private final int dano_base = 15;

    @Override
    public void atacar(Personagem atacante, Personagem alvo){
        int dano = dano_base + atacante.getForca();
        System.out.println(atacante.getNome() + " ataca com Espada Longa causando " + dano + " de dano!");
        alvo.receberDano(dano);
    }

    @Override
    public String getNome(){
        return "Espada longa";
    }

    @Override
    public int getCustoMana() {
        return 0;
    }

}
