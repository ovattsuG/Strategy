/**
 * ==========================================================================
 * PADRÃO DE PROJETO: STRATEGY (GoF - Comportamental)
 * ==========================================================================
 *
 * Intenção: Definir uma família de algoritmos, encapsular cada um deles e
 * torná-los intercambiáveis. O Strategy permite que o algoritmo varie
 * independentemente dos clientes que o utilizam.
 *
 * Esta interface representa o papel de "Strategy" no padrão.
 * Ela declara o contrato comum que todas as estratégias concretas
 * de movimento do robô devem implementar.
 *
 * ==========================================================================
 */
public interface EstrategiaMovimento {

    /**
     * Executa o movimento do robô por uma determinada distância.
     *
     * Cada implementação concreta define seu próprio algoritmo de locomoção,
     * variando em velocidade, consumo de energia e precisão.
     *
     * @param distancia a distância em metros que o robô deve percorrer.
     *                  Deve ser um valor positivo.
     */
    void mover(int distancia);
}
