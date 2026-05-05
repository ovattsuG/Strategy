import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ==========================================================================
 * TESTES UNITÁRIOS — Padrão Strategy: Robô Autônomo
 * ==========================================================================
 *
 * Cobertura de testes:
 *   1. Construção e validação do Robô (Context)
 *   2. Troca dinâmica de estratégias (setEstrategia)
 *   3. Consumo de bateria por tipo de estratégia
 *   4. Proteção automática por bateria crítica
 *   5. Comportamento individual de cada estratégia concreta
 *   6. Casos de borda (bateria zero, distância zero, etc.)
 *
 * Framework: JUnit 5 (Jupiter)
 * ==========================================================================
 */
@DisplayName("Padrão Strategy — Robô Autônomo")
class RoboTest {

    private Robo robo;

    /** Captura a saída do console para verificação nos testes. */
    private ByteArrayOutputStream saidaConsole;
    private PrintStream saidaOriginal;

    @BeforeEach
    void setUp() {
        // Redireciona System.out para capturar as mensagens impressas
        saidaOriginal = System.out;
        saidaConsole = new ByteArrayOutputStream();
        System.setOut(new PrintStream(saidaConsole));

        // Cria um robô padrão para a maioria dos testes
        robo = new Robo("TestBot", 100, new ModoEsportivo());
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        // Restaura System.out original
        System.setOut(saidaOriginal);
    }

    // ═══════════════════════════════════════════════════════════════
    //  TESTES DE CONSTRUÇÃO E VALIDAÇÃO
    // ═══════════════════════════════════════════════════════════════

    @Nested
    @DisplayName("Construção do Robô")
    class ConstrucaoTest {

        @Test
        @DisplayName("Deve criar robô com valores válidos")
        void deveCriarRoboComValoresValidos() {
            Robo r = new Robo("Atlas", 80, new ModoEco());

            assertEquals("Atlas", r.getNome());
            assertEquals(80, r.getNivelBateria());
            assertInstanceOf(ModoEco.class, r.getEstrategiaAtual());
        }

        @Test
        @DisplayName("Deve lançar exceção quando estratégia for nula")
        void deveLancarExcecaoQuandoEstrategiaNula() {
            IllegalArgumentException excecao = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Robo("Erro", 50, null)
            );
            assertTrue(excecao.getMessage().contains("não pode ser nula"));
        }

        @Test
        @DisplayName("Deve lançar exceção quando bateria for negativa")
        void deveLancarExcecaoQuandoBateriaNegativa() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new Robo("Erro", -1, new ModoEco())
            );
        }

        @Test
        @DisplayName("Deve lançar exceção quando bateria for maior que 100")
        void deveLancarExcecaoQuandoBateriaExcede100() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new Robo("Erro", 101, new ModoEco())
            );
        }

        @Test
        @DisplayName("Deve aceitar bateria nos limites válidos (0 e 100)")
        void deveAceitarBateriaNosLimites() {
            assertDoesNotThrow(() -> new Robo("Min", 0, new ModoEco()));
            assertDoesNotThrow(() -> new Robo("Max", 100, new ModoEco()));
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  TESTES DE TROCA DINÂMICA DE ESTRATÉGIA
    // ═══════════════════════════════════════════════════════════════

    @Nested
    @DisplayName("Troca Dinâmica de Estratégia (setEstrategia)")
    class TrocaEstrategiaTest {

        @Test
        @DisplayName("Deve trocar de ModoEsportivo para ModoEco")
        void deveTrocarDeEsportivoParaEco() {
            assertInstanceOf(ModoEsportivo.class, robo.getEstrategiaAtual());

            robo.setEstrategia(new ModoEco());

            assertInstanceOf(ModoEco.class, robo.getEstrategiaAtual());
        }

        @Test
        @DisplayName("Deve trocar de ModoEco para ModoPreciso")
        void deveTrocarDeEcoParaPreciso() {
            robo.setEstrategia(new ModoEco());
            robo.setEstrategia(new ModoPreciso());

            assertInstanceOf(ModoPreciso.class, robo.getEstrategiaAtual());
        }

        @Test
        @DisplayName("Deve trocar de ModoPreciso para ModoEsportivo")
        void deveTrocarDeDecisoParaEsportivo() {
            robo.setEstrategia(new ModoPreciso());
            robo.setEstrategia(new ModoEsportivo());

            assertInstanceOf(ModoEsportivo.class, robo.getEstrategiaAtual());
        }

        @Test
        @DisplayName("Deve permitir múltiplas trocas sequenciais")
        void devePermitirMultiplasTrocas() {
            robo.setEstrategia(new ModoEco());
            robo.setEstrategia(new ModoPreciso());
            robo.setEstrategia(new ModoEsportivo());
            robo.setEstrategia(new ModoEco());

            assertInstanceOf(ModoEco.class, robo.getEstrategiaAtual());
        }

        @Test
        @DisplayName("Deve lançar exceção ao tentar definir estratégia nula")
        void deveLancarExcecaoComEstrategiaNula() {
            IllegalArgumentException excecao = assertThrows(
                    IllegalArgumentException.class,
                    () -> robo.setEstrategia(null)
            );
            assertTrue(excecao.getMessage().contains("não pode ser nula"));
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  TESTES DE CONSUMO DE BATERIA
    // ═══════════════════════════════════════════════════════════════

    @Nested
    @DisplayName("Consumo de Bateria por Estratégia")
    class ConsumoBateriaTest {

        @Test
        @DisplayName("ModoEsportivo deve consumir mais bateria (distancia/10)")
        void modoEsportivoDeveConsumirMais() {
            robo = new Robo("Test", 100, new ModoEsportivo());
            robo.executarMovimento(100);

            // Consumo: 100/10 = 10 → bateria: 100 - 10 = 90
            assertEquals(90, robo.getNivelBateria());
        }

        @Test
        @DisplayName("ModoEco deve consumir menos bateria (distancia/50)")
        void modoEcoDeveConsumirMenos() {
            robo = new Robo("Test", 100, new ModoEco());
            robo.executarMovimento(100);

            // Consumo: 100/50 = 2 → bateria: 100 - 2 = 98
            assertEquals(98, robo.getNivelBateria());
        }

        @Test
        @DisplayName("ModoPreciso deve consumir bateria moderada (distancia/20)")
        void modoPrecisoDeveConsumirModerado() {
            robo = new Robo("Test", 100, new ModoPreciso());
            robo.executarMovimento(100);

            // Consumo: 100/20 = 5 → bateria: 100 - 5 = 95
            assertEquals(95, robo.getNivelBateria());
        }

        @Test
        @DisplayName("Bateria nunca deve ficar negativa")
        void bateriaNuncaDeveSerNegativa() {
            robo = new Robo("Test", 5, new ModoEco());
            robo.executarMovimento(1000);

            assertTrue(robo.getNivelBateria() >= 0,
                    "Bateria não pode ser negativa, valor: " + robo.getNivelBateria());
        }

        @Test
        @DisplayName("Distância zero não deve consumir bateria")
        void distanciaZeroNaoDeveConsumirBateria() {
            robo = new Robo("Test", 50, new ModoEsportivo());
            robo.executarMovimento(0);

            assertEquals(50, robo.getNivelBateria());
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  TESTES DE PROTEÇÃO AUTOMÁTICA (BATERIA CRÍTICA)
    // ═══════════════════════════════════════════════════════════════

    @Nested
    @DisplayName("Proteção Automática por Bateria Crítica (≤ 15%)")
    class ProtecaoAutomaticaTest {

        @Test
        @DisplayName("Deve forçar ModoEco quando bateria ≤ 15% e estratégia não é Eco")
        void deveForcarModoEcoComBateriaCritica() {
            robo = new Robo("Test", 10, new ModoEsportivo());
            robo.executarMovimento(50);

            assertInstanceOf(ModoEco.class, robo.getEstrategiaAtual(),
                    "Deveria ter trocado automaticamente para ModoEco");
        }

        @Test
        @DisplayName("Deve forçar ModoEco quando bateria está exatamente em 15%")
        void deveForcarModoEcoComBateriaExatamente15() {
            robo = new Robo("Test", 15, new ModoPreciso());
            robo.executarMovimento(50);

            assertInstanceOf(ModoEco.class, robo.getEstrategiaAtual(),
                    "Com 15% de bateria, deveria trocar para ModoEco");
        }

        @Test
        @DisplayName("Não deve trocar se bateria > 15%")
        void naoDeveTrocarSeBateriaAcimaDe15() {
            robo = new Robo("Test", 50, new ModoEsportivo());
            robo.executarMovimento(50);

            assertInstanceOf(ModoEsportivo.class, robo.getEstrategiaAtual(),
                    "Com bateria acima de 15%, não deveria trocar a estratégia");
        }

        @Test
        @DisplayName("Não deve trocar se já está em ModoEco com bateria crítica")
        void naoDeveTrocarSeJaEstaEmModoEco() {
            robo = new Robo("Test", 10, new ModoEco());
            robo.executarMovimento(50);

            assertInstanceOf(ModoEco.class, robo.getEstrategiaAtual(),
                    "Já está em ModoEco, não deveria criar nova instância desnecessária");
        }

        @Test
        @DisplayName("Deve forçar ModoEco com bateria zero")
        void deveForcarModoEcoComBateriaZero() {
            robo = new Robo("Test", 0, new ModoEsportivo());
            robo.executarMovimento(100);

            assertInstanceOf(ModoEco.class, robo.getEstrategiaAtual());
            assertEquals(0, robo.getNivelBateria());
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  TESTES DAS ESTRATÉGIAS CONCRETAS (saída do console)
    // ═══════════════════════════════════════════════════════════════

    @Nested
    @DisplayName("Estratégias Concretas — Saída do Console")
    class EstrategiasConcreasTest {

        @Test
        @DisplayName("ModoEsportivo deve imprimir indicadores de velocidade")
        void modoEsportivoDeveImprimirVelocidade() {
            EstrategiaMovimento modo = new ModoEsportivo();
            modo.mover(100);

            String saida = saidaConsole.toString();
            assertTrue(saida.contains("MODO ESPORTIVO"), "Deve conter o nome do modo");
            assertTrue(saida.contains("120 km/h"), "Deve mostrar velocidade de 120 km/h");
            assertTrue(saida.contains("ALTO CONSUMO"), "Deve indicar alto consumo");
        }

        @Test
        @DisplayName("ModoEco deve imprimir indicadores de economia")
        void modoEcoDeveImprimirEconomia() {
            EstrategiaMovimento modo = new ModoEco();
            modo.mover(100);

            String saida = saidaConsole.toString();
            assertTrue(saida.contains("MODO ECO"), "Deve conter o nome do modo");
            assertTrue(saida.contains("30 km/h"), "Deve mostrar velocidade de 30 km/h");
            assertTrue(saida.contains("BAIXO CONSUMO"), "Deve indicar baixo consumo");
            assertTrue(saida.contains("ATIVADA"), "Deve indicar frenagem regenerativa");
        }

        @Test
        @DisplayName("ModoPreciso deve imprimir indicadores de sensores")
        void modoPrecisoDeveImprimirSensores() {
            EstrategiaMovimento modo = new ModoPreciso();
            modo.mover(100);

            String saida = saidaConsole.toString();
            assertTrue(saida.contains("MODO PRECISO"), "Deve conter o nome do modo");
            assertTrue(saida.contains("5 km/h"), "Deve mostrar velocidade de 5 km/h");
            assertTrue(saida.contains("LIDAR"), "Deve listar sensor LIDAR");
            assertTrue(saida.contains("TODOS ATIVOS"), "Deve indicar todos sensores ativos");
        }

        @Test
        @DisplayName("Todas as estratégias devem imprimir a distância recebida")
        void todasEstrategiasDevemImprimirDistancia() {
            EstrategiaMovimento[] estrategias = {
                new ModoEsportivo(), new ModoEco(), new ModoPreciso()
            };

            for (EstrategiaMovimento estrategia : estrategias) {
                saidaConsole.reset();
                estrategia.mover(250);

                String saida = saidaConsole.toString();
                assertTrue(saida.contains("250 metros"),
                        estrategia.getClass().getSimpleName() + " deve imprimir a distância");
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  TESTES DE POLIMORFISMO E INTERCAMBIABILIDADE
    // ═══════════════════════════════════════════════════════════════

    @Nested
    @DisplayName("Polimorfismo e Intercambiabilidade")
    class PolimorfismoTest {

        @Test
        @DisplayName("Todas as estratégias devem ser do tipo EstrategiaMovimento")
        void todasEstrategiasDevemImplementarInterface() {
            EstrategiaMovimento esportivo = new ModoEsportivo();
            EstrategiaMovimento eco = new ModoEco();
            EstrategiaMovimento preciso = new ModoPreciso();

            assertInstanceOf(EstrategiaMovimento.class, esportivo);
            assertInstanceOf(EstrategiaMovimento.class, eco);
            assertInstanceOf(EstrategiaMovimento.class, preciso);
        }

        @Test
        @DisplayName("Robô deve aceitar qualquer implementação de EstrategiaMovimento")
        void roboDeveAceitarQualquerEstrategia() {
            // Estratégia anônima (nova implementação sem modificar Robo = OCP)
            EstrategiaMovimento estrategiaCustom = distancia ->
                    System.out.println("Modo Custom: movendo " + distancia + "m");

            assertDoesNotThrow(() -> {
                Robo r = new Robo("Custom", 100, estrategiaCustom);
                r.executarMovimento(50);
            });
        }

        @Test
        @DisplayName("Deve executar múltiplos movimentos com estratégias diferentes")
        void deveExecutarMultiplosMovimentos() {
            robo = new Robo("Multi", 100, new ModoEsportivo());

            robo.executarMovimento(50);   // Esportivo
            int bateriaAposEsportivo = robo.getNivelBateria();

            robo.setEstrategia(new ModoEco());
            robo.executarMovimento(50);   // Eco
            int bateriaAposEco = robo.getNivelBateria();

            robo.setEstrategia(new ModoPreciso());
            robo.executarMovimento(50);   // Preciso
            int bateriaAposPreciso = robo.getNivelBateria();

            // A bateria deve diminuir progressivamente
            assertTrue(bateriaAposEsportivo < 100);
            assertTrue(bateriaAposEco < bateriaAposEsportivo);
            assertTrue(bateriaAposPreciso < bateriaAposEco);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  TESTES DE GETTERS
    // ═══════════════════════════════════════════════════════════════

    @Nested
    @DisplayName("Getters")
    class GettersTest {

        @Test
        @DisplayName("getNome deve retornar o nome configurado no construtor")
        void getNomeDeveRetornarNomeConfigurado() {
            assertEquals("TestBot", robo.getNome());
        }

        @Test
        @DisplayName("getNivelBateria deve retornar valor atualizado após movimento")
        void getNivelBateriaDeveRetornarValorAtualizado() {
            int bateriaInicial = robo.getNivelBateria();
            robo.executarMovimento(100);
            int bateriaApos = robo.getNivelBateria();

            assertTrue(bateriaApos < bateriaInicial,
                    "Bateria deve diminuir após movimento");
        }

        @Test
        @DisplayName("getEstrategiaAtual deve refletir a última estratégia definida")
        void getEstrategiaAtualDeveRefletirUltimaEstrategia() {
            robo.setEstrategia(new ModoPreciso());
            assertInstanceOf(ModoPreciso.class, robo.getEstrategiaAtual());

            robo.setEstrategia(new ModoEco());
            assertInstanceOf(ModoEco.class, robo.getEstrategiaAtual());
        }
    }
}
