import java.util.Scanner;

import ClassesPersonagens.Guerreiro;
import ClassesPersonagens.Mago;
import arsenal.EspadaLonga;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do seu guerreiro: ");
        String nomeGuerreiro = sc.nextLine();

        System.out.print("Digite o nome do seu mago inimigo: ");
        String nomeMago = sc.nextLine();

        Guerreiro guerreiro = new Guerreiro(nomeGuerreiro);
        Mago mago = new Mago(nomeMago);
        EspadaLonga espada = new EspadaLonga();

        // Equipar arma
        guerreiro.equiparArma(espada);

        System.out.println("\n--- INÍCIO DO COMBATE ---");
        guerreiro.atacar(mago);
        mago.atkMagiaNegra(guerreiro);
        guerreiro.atacar(mago);
        System.out.println("--- FIM DO COMBATE ---");

        sc.close();
    }
}
