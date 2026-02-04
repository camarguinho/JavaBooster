/**
 * Sealed Classes — controle explícito de herança (Java 17+)
 *
 * Motivação:
 * 1. Controlar quem pode estender uma classe ou interface.
 * 2. Ajuda em modelagem de domínios fechados (ex.: estados, eventos, tokens).
 *
 * Quando usarÇ
 * 1. Modelagem de domínios fechados
 * 2. Quando quer garantir que só tipos específicos existam
 * 3. Quando quer switches exaustivos (pattern matching)
 *
 * Quando evitarÇ
 * 1. Em APIs abertas
 * 2. Quando a hierarquia ainda está evoluindo
 */
public sealed interface Forma permits Circulo{
}
