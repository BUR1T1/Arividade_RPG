package Arsenal;

import base.Arma;
import base.Personagem;

public class CajadoMagico implements Arma {
    private final int danobase = 15;
    private final int custoMana = 0;

    /*Ataque*/
    @Override
    public void atacar(Personagem atacante, Personagem alvo){
        System.out.println(atacante.getNome() + "Ataque com adaga sangrenta");
        int dano = danobase + atacante.getForca();
        alvo.receberDano(dano);
    }

    @Override
    public String getNome(){
        return "Cajado Magico";
    }

    @Override
    public int getCustoMana(){
        return custoMana;
    }
}
