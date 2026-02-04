import java.util.concurrent.Executors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //learningVar();
        //learningRecords();
        //System.out.println(learningPatternMatchOnSwitch(1));
        //learningPatternMatchOnInstanceOf("Camargo");
        //learningTextBlocks();
        learningVirtualThreads();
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

    /**
     * Pattern Matching no switch (Java 17+)
     *
     * Quando usar
     * 1. Quando precisa tratar múltiplos tipos
     * 2. Quando quer eliminar casts
     * 3. Quando quer switches mais expressivos
     *
     * Quando evitar
     * 1. Em lógica muito complexa dentro do switch
     * 2. Quando o polimorfismo resolveria melhor
     */
    private static String learningPatternMatchOnSwitch(Object obj) {
        return switch (obj) {
            case Integer i -> "Numero: " + i;
            case String s -> "Texto:  " + s.toUpperCase();
            case null -> "Nulo";
            default -> "Desconhecido";
        };
    }

    /**
     * Pattern Matching no instanceof
     *
     * Quando usar
     * 1. Quando quer eliminar casts
     */
    private static void learningPatternMatchOnInstanceOf(Object obj) {
        if(obj instanceof String s) {
            System.out.println(s.toUpperCase());
        } else {
            System.out.println("Não é String");
        }
    }

    /**
     * Text Blocks — Strings multilinha (Java 15+)
     *
     * Motivação:
     * -Eliminar concatenações e escapes desnecessários.
     * -Ótimo para JSON, SQL, HTML, XML, templates.
     *
     * Quando usar:
     * SQL / JSON / HTML / Templates de e-mail / Logs estruturados
     *
     * Quando evitar:
     * -Strings curtas
     * -Quando precisa de interpolação (Java ainda não tem nativamente)
     */
    private static void learningTextBlocks(){
        String json = """
                {
                    "nome": "Camargo",
                    "idade": 35
                }
                """;

        System.out.println(json);
    }

    /**
     * Virtual Threads — concorrência leve (Java 21)
     *
     * Motivação
     * -Resolver o problema clássico do Java: threads são pesadas.
     * -Resolver o caos de callbacks futures, cancelamentos dificeis, erros perdidos.
     *
     * Virtual Threads:
     * 1. são extremamente leves
     * 2. permitem milhões de execuções concorrentes
     * 3. simplificam IO-bound sem precisar de reatividade
     *
     * Quando usar:
     * 1. IO-bound (chamadas HTTP, DB)
     * 2. Servidores web
     * 3. Workers de alta concorrência
     * 4. Substituir reatividade quando ela complica demais
     *
     * Quando evitar:
     * 1. Tarefas CPU-bound (não trazem ganho)
     * 2. Quando precisa de controle fino de threads nativas
     */
    public static void learningVirtualThreads(){
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 1000; i++) {
                executor.submit(() -> {
                    Thread.sleep(100);
                    long id = Thread.currentThread().threadId();
                    System.out.println("Executando em virtual thread" + id);
                    return "ok";
                });
            }
        }
    }

}
