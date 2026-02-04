//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //learningVar();
        //learningRecords();
    }

    /**
     * VAR - Inferencia de tipos (Java 10+)
     *
     * Reduz verbosidade sem perder segurança de tipos.
     * O compilador infere o tipo, mas o código continua fortemente tipado.
     *
     * Quando usar:
     * 1. Quando o tipo é óbvio pelo lado direito.
     * 2. Em streams e lambdas, onde os tipos são longos.
     * 3. Em testes, para reduzir ruído visual.
     *
     * Quando evitar:
     * 1. Quando o tipo não é claro:
     */
    private static void learningVar() {
        var nome = "Camargo";
        var idade = 35;

        System.out.printf("Nome: %s%nIdade: %d", nome, idade);
    }

    /**
     * Records — DTOs imutáveis com menos código (Java 16+)
     *
     * Motivação: Eliminar boilerplate de classes simples (DTOs, Value Objects).
     * O Java gera automaticamente:
     *
     * construtor / getters / equals / hashCode / toString
     *
     * Quando usar
     * 1. DTOs
     * 2. Value Objects
     * 3. Objetos imutáveis
     * 4. Respostas de API
     *
     * Quando evitar
     * 1. Quando precisa de mutabilidade
     * 2. Quando precisa de herança (records são final)
     * 3. Quando precisa de lógica complexa no objeto
     */
    private static void learningRecords() {
        var user = new Usuario("Camargo", 35);
        System.out.println(user);
    }
}
