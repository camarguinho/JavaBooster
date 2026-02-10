# Virtual Threads no Java 21 — Guia Rápido (Arquitetura + Código)

Este projeto demonstra como usar **Virtual Threads (Project Loom)** no Java 21, com foco em:
- arquitetura
- escalabilidade
- chamadas HTTP bloqueantes
- JDBC com DriverManager e HikariCP

---

# 🧱 1. Parte Arquitetural

## O que são Virtual Threads?
Virtual Threads são threads leves gerenciadas pela JVM, não pelo sistema operacional.  
Elas permitem que código **síncrono** escale como código **assíncrono**, sem complexidade.

### Comparação rápida

| Característica | Platform Thread | Virtual Thread |
|----------------|-----------------|----------------|
| Criada pelo SO | Sim | Não |
| Custo de criação | Alto | Muito baixo |
| Escalabilidade | Limitada | Altíssima |
| Bloqueio | Caro | Barato |
| Ideal para | CPU-bound | I/O-bound |

---

## Por que isso importa?
Com Virtual Threads:

- o gargalo deixa de ser **threads** e passa a ser **I/O**
- frameworks reativos viram opcionais
- código síncrono escala naturalmente
- debugging fica mais simples
- throughput aumenta sem aumentar custo de infraestrutura

---

## Quando NÃO usar Virtual Threads
Virtual Threads **não ajudam** quando o código é **CPU-bound**, como:

- criptografia pesada
- compressão
- loops intensivos
- bibliotecas JNI que não cooperam

Nesses casos, a Virtual Thread fica **presa** a uma Platform Thread (*thread pinning*).

---

## Papel do HikariCP com Virtual Threads
Antes: HikariCP controlava **threads + conexões**  
Agora: HikariCP controla **apenas conexões**

Virtual Threads tornam pools de threads desnecessários.

---

# 🧪 2. Parte Técnica (Código)

## Criando Virtual Threads

```java
Thread.startVirtualThread(() -> {
    System.out.println("Rodando em uma Virtual Thread!");
});
