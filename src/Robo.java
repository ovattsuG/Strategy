/**
 * ==========================================================================
 * CONTEXTO: Robô Autônomo
 * ==========================================================================
 *
 * Esta classe representa o papel de "Context" no padrão Strategy.
 *
 * O Contexto mantém uma referência para um objeto Strategy (EstrategiaMovimento)
 * e delega a execução do algoritmo de locomoção para esse objeto.
 *
 * Responsabilidades:
 * - Manter o estado interno do robô (nome, nível de bateria).
 * - Permitir a troca dinâmica da estratégia de movimento em tempo de execução.
 * - Delegar a lógica de movimento para a estratégia atual.
 * - Gerenciar o consumo de bateria e adaptar automaticamente a estratégia
 *   quando o nível de energia estiver crítico.
 *
 * Princípio aplicado: Open/Closed Principle (OCP)
 * → A classe Robo está ABERTA para extensão (novas estratégias) e
 *   FECHADA para modificação (não precisa alterar código existente).
 *
 * ==========================================================================
 */
public class Robo {

    /** Nome identificador do robô. */
    private final String nome;

    /** Nível atual de bateria do robô (0 a 100). */
    private int nivelBateria;

    /**
     * Referência para a estratégia de movimento atual.
     * Este é o ponto central do padrão Strategy: a composição por interface.
     */
    private EstrategiaMovimento estrategiaAtual;

    /** Limiar de bateria abaixo do qual o robô força o modo econômico. */
    private static final int LIMIAR_BATERIA_CRITICA = 15;

    /**
     * Constrói um novo robô com nome, bateria e estratégia inicial.
     *
     * @param nome             nome identificador do robô
     * @param nivelBateria     nível de bateria inicial (0 a 100)
     * @param estrategiaInicial estratégia de movimento inicial
     * @throws IllegalArgumentException se a estratégia for nula ou bateria inválida
     */
    public Robo(String nome, int nivelBateria, EstrategiaMovimento estrategiaInicial) {
        if (estrategiaInicial == null) {
            throw new IllegalArgumentException("A estratégia de movimento não pode ser nula.");
        }
        if (nivelBateria < 0 || nivelBateria > 100) {
            throw new IllegalArgumentException("O nível de bateria deve estar entre 0 e 100.");
        }

        this.nome = nome;
        this.nivelBateria = nivelBateria;
        this.estrategiaAtual = estrategiaInicial;

        System.out.printf("%n🤖 Robô \"%s\" inicializado | Bateria: %d%% | Estratégia: %s%n%n",
                nome, nivelBateria, estrategiaInicial.getClass().getSimpleName());
    }

    /**
     * Altera a estratégia de movimento do robô em tempo de execução.
     *
     * Este método é a essência do padrão Strategy: permite que o comportamento
     * do robô seja modificado dinamicamente sem alterar a classe Robo.
     *
     * @param novaEstrategia a nova estratégia de movimento a ser utilizada
     * @throws IllegalArgumentException se a estratégia for nula
     */
    public void setEstrategia(EstrategiaMovimento novaEstrategia) {
        if (novaEstrategia == null) {
            throw new IllegalArgumentException("A estratégia de movimento não pode ser nula.");
        }

        String estrategiaAnterior = this.estrategiaAtual.getClass().getSimpleName();
        this.estrategiaAtual = novaEstrategia;

        System.out.printf("%n🔄 [%s] Estratégia alterada: %s ➜ %s%n%n",
                nome, estrategiaAnterior, novaEstrategia.getClass().getSimpleName());
    }

    /**
     * Executa o movimento do robô, delegando para a estratégia atual.
     *
     * Antes de mover, verifica se a bateria está em nível crítico.
     * Se estiver, força automaticamente a troca para o ModoEco.
     *
     * @param distancia a distância em metros a ser percorrida
     */
    public void executarMovimento(int distancia) {
        System.out.printf("┌─────────────────────────────────────────────┐%n");
        System.out.printf("│  🤖 Robô: %-20s Bateria: %3d%% │%n", nome, nivelBateria);
        System.out.printf("└─────────────────────────────────────────────┘%n");

        // Verificação de segurança: bateria crítica força modo econômico
        if (nivelBateria <= LIMIAR_BATERIA_CRITICA
                && !(estrategiaAtual instanceof ModoEco)) {
            System.out.println("⚠️  ALERTA: Bateria crítica! Forçando troca para Modo Eco...");
            setEstrategia(new ModoEco());
        }

        // Delegação para a estratégia atual (princípio do padrão Strategy)
        estrategiaAtual.mover(distancia);

        // Simula consumo de bateria após o movimento
        simularConsumoBateria(distancia);
    }

    /**
     * Simula o consumo de bateria com base na distância percorrida
     * e no tipo de estratégia em uso.
     *
     * @param distancia a distância percorrida em metros
     */
    private void simularConsumoBateria(int distancia) {
        int consumo;

        if (estrategiaAtual instanceof ModoEsportivo) {
            consumo = Math.min(distancia / 10, nivelBateria);
        } else if (estrategiaAtual instanceof ModoEco) {
            consumo = Math.min(distancia / 50, nivelBateria);
        } else {
            consumo = Math.min(distancia / 20, nivelBateria);
        }

        nivelBateria = Math.max(0, nivelBateria - consumo);
        System.out.printf("%n   🔋 Bateria restante: %d%% (consumiu %d%%)%n%n", nivelBateria, consumo);
    }

    // ==================== Getters ====================

    /**
     * Retorna o nome do robô.
     * @return nome do robô
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna o nível atual de bateria.
     * @return nível de bateria (0 a 100)
     */
    public int getNivelBateria() {
        return nivelBateria;
    }

    /**
     * Retorna a estratégia de movimento atualmente configurada.
     * @return estratégia de movimento atual
     */
    public EstrategiaMovimento getEstrategiaAtual() {
        return estrategiaAtual;
    }
}
