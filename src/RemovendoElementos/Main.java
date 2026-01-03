/*
Você está trabalhando no sistema de gestão de uma escola,
garantindo que a lista de estudantes esteja sempre correta.
Durante uma revisão nos cadastros, percebeu que um nome foi
adicionado incorretamente: “Pedro”. Para evitar confusões na
emissão de certificados e registros, você precisa corrigir essa
informação imediatamente.

Sua tarefa é remover o nome “Pedro” da lista. Considere que a
lista inicial possui os seguintes nomes: Joana, Lucas, Pedro e
Antônio.
 */
package RemovendoElementos;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        List<String> alunos = new ArrayList<>();
        alunos.add("Joana");
        alunos.add("Lucas");
        alunos.add("Pedro");
        alunos.add("Antônio");

        System.out.println("Lista inicial: " + alunos);

        alunos.remove("Pedro");

        System.out.println("Lista após a exclusão: " + alunos);
    }
}
