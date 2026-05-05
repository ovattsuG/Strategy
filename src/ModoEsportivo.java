/**
 * ==========================================================================
 * ESTRATÉGIA CONCRETA: Modo Esportivo
 * ==========================================================================
 *
 * Esta classe representa o papel de "ConcreteStrategy" no padrão Strategy.
 *
 * Foco: VELOCIDADE MÁXIMA
 * - Prioriza a velocidade de deslocamento acima de tudo.
 * - Consome mais energia por metro percorrido.
 * - Ideal para terrenos planos e situações de urgência.
 *
 * ==========================================================================
 */
public class ModoEsportivo implements EstrategiaMovimento {

    /** Velocidade de cruzeiro do modo esportivo em km/h. */
    private static final int VELOCIDADE_KMH = 120;

    /** Fator de consumo de energia por metro (unidades arbitrárias). */
    private static final double CONSUMO_POR_METRO = 2.5;

    /**
     * Move o robô na velocidade máxima, priorizando rapidez sobre eficiência.
     *
     * @param distancia a distância em metros a ser percorrida
     */
    @Override
    public void mover(int distancia) {
        double energiaGasta = distancia * CONSUMO_POR_METRO;
        double tempoEstimadoSegundos = (distancia / 1000.0) / (VELOCIDADE_KMH / 3600.0);

        System.out.println("══════════════════════════════════════════════");
        System.out.println("🏎️  [MODO ESPORTIVO] Locomoção iniciada!");
        System.out.println("──────────────────────────────────────────────");
        System.out.printf("   ➤ Distância........: %d metros%n", distancia);
        System.out.printf("   ➤ Velocidade.......: %d km/h (MÁXIMA)%n", VELOCIDADE_KMH);
        System.out.printf("   ➤ Tempo estimado...: %.2f segundos%n", tempoEstimadoSegundos);
        System.out.printf("   ➤ Energia gasta....: %.1f unidades (ALTO CONSUMO)%n", energiaGasta);
        System.out.println("   ➤ Sensores.........: DESATIVADOS (prioridade: velocidade)");
        System.out.println("══════════════════════════════════════════════");
    }
}
