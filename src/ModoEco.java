/**
 * ==========================================================================
 * ESTRATÉGIA CONCRETA: Modo Econômico
 * ==========================================================================
 *
 * Esta classe representa o papel de "ConcreteStrategy" no padrão Strategy.
 *
 * Foco: ECONOMIA DE ENERGIA
 * - Minimiza o consumo de bateria por metro percorrido.
 * - Opera em velocidade reduzida para maximizar a autonomia.
 * - Ideal para situações de bateria baixa ou longas distâncias.
 *
 * ==========================================================================
 */
public class ModoEco implements EstrategiaMovimento {

    /** Velocidade de cruzeiro do modo econômico em km/h. */
    private static final int VELOCIDADE_KMH = 30;

    /** Fator de consumo de energia por metro (unidades arbitrárias). */
    private static final double CONSUMO_POR_METRO = 0.5;

    /**
     * Move o robô de forma econômica, priorizando autonomia de bateria.
     *
     * @param distancia a distância em metros a ser percorrida
     */
    @Override
    public void mover(int distancia) {
        double energiaGasta = distancia * CONSUMO_POR_METRO;
        double tempoEstimadoSegundos = (distancia / 1000.0) / (VELOCIDADE_KMH / 3600.0);

        System.out.println("══════════════════════════════════════════════");
        System.out.println("🌿  [MODO ECO] Locomoção iniciada!");
        System.out.println("──────────────────────────────────────────────");
        System.out.printf("   ➤ Distância........: %d metros%n", distancia);
        System.out.printf("   ➤ Velocidade.......: %d km/h (REDUZIDA)%n", VELOCIDADE_KMH);
        System.out.printf("   ➤ Tempo estimado...: %.2f segundos%n", tempoEstimadoSegundos);
        System.out.printf("   ➤ Energia gasta....: %.1f unidades (BAIXO CONSUMO)%n", energiaGasta);
        System.out.println("   ➤ Sensores.........: BÁSICOS (detecção de obstáculos)");
        System.out.println("   ➤ Regeneração......: ATIVADA (frenagem regenerativa)");
        System.out.println("══════════════════════════════════════════════");
    }
}
