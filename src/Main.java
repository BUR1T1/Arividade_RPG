import java.util.Scanner;
import ClassesPersonagens.Guerreiro;
import Arsenal.EspadaLonga;
import ClassesPersonagens.Mago;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do seu guerreiro: ");
        String nome = sc.nextLine();

        Guerreiro guerreiro = new Guerreiro("Gustavo");
        EspadaLonga espada = new EspadaLonga();

        guerreiro.equiparArma(espada);
        guerreiro.atacar(new Mago("Inimigo"));

        sc.close();
    }
}
