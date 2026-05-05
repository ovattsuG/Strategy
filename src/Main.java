/**
 * ==========================================================================
 * DEMONSTRAÇÃO: Padrão Strategy — Robô Autônomo
 * ==========================================================================
 *
 * Esta classe demonstra o funcionamento do padrão Strategy através de
 * cenários reais de operação de um robô autônomo.
 *
 * Cenários demonstrados:
 *   1. Robô inicia em Modo Esportivo (terreno plano, urgência).
 *   2. Troca para Modo Preciso (terreno acidentado, mapeamento).
 *   3. Troca para Modo Eco (bateria baixa, longa distância).
 *   4. Demonstra troca automática por bateria crítica.
 *
 * ==========================================================================
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║     PADRÃO STRATEGY — SISTEMA DE CONTROLE DO ROBÔ      ║");
        System.out.println("║           Robô Autônomo com Locomoção Adaptativa        ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");

        // ──────────────────────────────────────────────
        // CENÁRIO 1: Inicialização com Modo Esportivo
        // Contexto: Terreno plano, missão urgente de resgate.
        // ──────────────────────────────────────────────
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  CENÁRIO 1: Terreno plano — Missão de resgate urgente");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // Criação do contexto (Robo) com uma estratégia concreta inicial
        Robo robo = new Robo("Atlas-7", 100, new ModoEsportivo());

        // Delegação: o robô executa o movimento usando a estratégia configurada
        robo.executarMovimento(200);

        // ──────────────────────────────────────────────
        // CENÁRIO 2: Troca para Modo Preciso
        // Contexto: Robô encontrou terreno rochoso e desconhecido.
        // ──────────────────────────────────────────────
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  CENÁRIO 2: Terreno rochoso — Mapeamento de ambiente");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // Troca dinâmica de estratégia em tempo de execução (essência do padrão)
        robo.setEstrategia(new ModoPreciso());
        robo.executarMovimento(50);

        // ──────────────────────────────────────────────
        // CENÁRIO 3: Troca para Modo Eco
        // Contexto: Bateria moderada, longa jornada de retorno à base.
        // ──────────────────────────────────────────────
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  CENÁRIO 3: Retorno à base — Maximizar autonomia");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        robo.setEstrategia(new ModoEco());
        robo.executarMovimento(500);

        // ──────────────────────────────────────────────
        // CENÁRIO 4: Bateria crítica — troca automática de segurança
        // Contexto: Robô com bateria muito baixa tenta usar Modo Esportivo.
        //           O sistema deve forçar a troca para Modo Eco.
        // ──────────────────────────────────────────────
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  CENÁRIO 4: Bateria crítica — Proteção automática");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // Cria novo robô com bateria baixa e tenta usar modo esportivo
        Robo roboEmergencia = new Robo("Scout-3", 10, new ModoEsportivo());
        System.out.println("⚡ Tentando mover com Modo Esportivo e bateria em 10%...");
        roboEmergencia.executarMovimento(100);

        // ──────────────────────────────────────────────
        // CENÁRIO 5: Demonstração de polimorfismo com array de estratégias
        // Contexto: Testa todas as estratégias sequencialmente para benchmark.
        // ──────────────────────────────────────────────
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  CENÁRIO 5: Benchmark — Comparação de estratégias");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        EstrategiaMovimento[] estrategias = {
            new ModoEsportivo(),
            new ModoEco(),
            new ModoPreciso()
        };

        Robo roboBenchmark = new Robo("Benchmark-1", 100, estrategias[0]);

        for (EstrategiaMovimento estrategia : estrategias) {
            roboBenchmark.setEstrategia(estrategia);
            roboBenchmark.executarMovimento(100);
        }

        // ──────────────────────────────────────────────
        // Resumo Final
        // ──────────────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                    DEMONSTRAÇÃO CONCLUÍDA               ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  ✅ Troca dinâmica de estratégia em tempo de execução   ║");
        System.out.println("║  ✅ Proteção automática por bateria crítica             ║");
        System.out.println("║  ✅ Polimorfismo via interface Strategy                 ║");
        System.out.println("║  ✅ Princípio Open/Closed (OCP) respeitado              ║");
        System.out.println("║  ✅ Composição sobre herança aplicada                   ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
}
