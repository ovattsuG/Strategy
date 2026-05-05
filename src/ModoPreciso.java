/**
 * ==========================================================================
 * ESTRATÉGIA CONCRETA: Modo Preciso
 * ==========================================================================
 *
 * Esta classe representa o papel de "ConcreteStrategy" no padrão Strategy.
 *
 * Foco: PRECISÃO E SENSORES
 * - Todos os sensores operam em capacidade máxima (LIDAR, ultrassônico, câmeras).
 * - Velocidade mínima para garantir mapeamento preciso do ambiente.
 * - Consumo moderado: motores lentos, mas sensores em alta demanda.
 * - Ideal para terrenos acidentados, ambientes desconhecidos ou mapeamento.
 *
 * ==========================================================================
 */
public class ModoPreciso implements EstrategiaMovimento {

    /** Velocidade de cruzeiro do modo preciso em km/h. */
    private static final int VELOCIDADE_KMH = 5;

    /** Fator de consumo de energia por metro (unidades arbitrárias). */
    private static final double CONSUMO_POR_METRO = 1.8;

    /**
     * Move o robô com precisão máxima, utilizando todos os sensores disponíveis.
     *
     * @param distancia a distância em metros a ser percorrida
     */
    @Override
    public void mover(int distancia) {
        double energiaGasta = distancia * CONSUMO_POR_METRO;
        double tempoEstimadoSegundos = (distancia / 1000.0) / (VELOCIDADE_KMH / 3600.0);

        System.out.println("══════════════════════════════════════════════");
        System.out.println("🎯  [MODO PRECISO] Locomoção iniciada!");
        System.out.println("──────────────────────────────────────────────");
        System.out.printf("   ➤ Distância........: %d metros%n", distancia);
        System.out.printf("   ➤ Velocidade.......: %d km/h (MÍNIMA)%n", VELOCIDADE_KMH);
        System.out.printf("   ➤ Tempo estimado...: %.2f segundos%n", tempoEstimadoSegundos);
        System.out.printf("   ➤ Energia gasta....: %.1f unidades (MODERADO)%n", energiaGasta);
        System.out.println("   ➤ Sensores.........: TODOS ATIVOS");
        System.out.println("       • LIDAR............: ✅ Resolução máxima");
        System.out.println("       • Ultrassônico.....: ✅ Varredura 360°");
        System.out.println("       • Câmeras..........: ✅ Visão estéreo ativa");
        System.out.println("       • IMU..............: ✅ Calibração contínua");
        System.out.println("══════════════════════════════════════════════");
    }
}
