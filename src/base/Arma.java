package base;
import base.Personagem;

public interface Arma {

    void atacar(Personagem alvo, Personagem atacante);
    String getNome();
    int getCustoMana();
}
