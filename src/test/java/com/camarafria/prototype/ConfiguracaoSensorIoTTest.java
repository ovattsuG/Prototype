package com.camarafria.prototype;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConfiguracaoSensorIoTTest {

    private ConfiguracaoSensorIoT prototipo;
    private double[][] matrizCalibracaoOriginal;

    @BeforeEach
    void setUp() {
        matrizCalibracaoOriginal = new double[][]{
                {1.0, 0.5, 0.0},
                {0.5, 1.0, 0.5},
                {0.0, 0.5, 1.0}
        };

        prototipo = new ConfiguracaoSensorIoT(
                "tcp://broker.camarafria.local:1883",
                matrizCalibracaoOriginal,
                5000L,
                "SENSOR-001",
                10.0,
                20.0
        );
    }

    @Nested
    @DisplayName("Clonagem básica")
    class ClonagemBasica {

        @Test
        @DisplayName("clone deve retornar instância diferente do original")
        void cloneDeveSerInstanciaDiferente() {
            ConfiguracaoSensorIoT clone = (ConfiguracaoSensorIoT) prototipo.clonar();

            assertNotSame(prototipo, clone);
        }

        @Test
        @DisplayName("clone deve manter os valores padrão do protótipo")
        void cloneDeveCopiarValoresPadrao() {
            ConfiguracaoSensorIoT clone = (ConfiguracaoSensorIoT) prototipo.clonar();

            assertEquals("tcp://broker.camarafria.local:1883", clone.getBrokerMqtt());
            assertEquals(5000L, clone.getIntervaloLeituraMs());
            assertArrayEquals(matrizCalibracaoOriginal, clone.getMatrizCalibracaoBase());
        }

        @Test
        @DisplayName("clone deve copiar os atributos específicos")
        void cloneDeveCopiarAtributosEspecificos() {
            ConfiguracaoSensorIoT clone = (ConfiguracaoSensorIoT) prototipo.clonar();

            assertEquals("SENSOR-001", clone.getIdSensor());
            assertEquals(10.0, clone.getPosicaoX());
            assertEquals(20.0, clone.getPosicaoY());
        }
    }

    @Nested
    @DisplayName("Deep Copy — isolamento de objetos mutáveis")
    class DeepCopy {

        @Test
        @DisplayName("alterar ID do clone não deve afetar o original")
        void alterarIdDoCloneNaoAfetaOriginal() {
            ConfiguracaoSensorIoT clone = (ConfiguracaoSensorIoT) prototipo.clonar();

            clone.setIdSensor("SENSOR-CLONE-999");

            assertEquals("SENSOR-001", prototipo.getIdSensor());
            assertEquals("SENSOR-CLONE-999", clone.getIdSensor());
        }

        @Test
        @DisplayName("alterar matriz de calibração do clone não deve afetar o original")
        void alterarMatrizDoCloneNaoAfetaOriginal() {
            ConfiguracaoSensorIoT clone = (ConfiguracaoSensorIoT) prototipo.clonar();

            clone.getMatrizCalibracaoBase()[0][0] = 99.99;

            assertEquals(1.0, prototipo.getMatrizCalibracaoBase()[0][0],
                    "A matriz do protótipo original foi corrompida pela alteração no clone!");
        }

        @Test
        @DisplayName("alterar matriz original não deve afetar o clone já criado")
        void alterarMatrizOriginalNaoAfetaClone() {
            ConfiguracaoSensorIoT clone = (ConfiguracaoSensorIoT) prototipo.clonar();

            prototipo.getMatrizCalibracaoBase()[1][1] = -999.0;

            assertEquals(1.0, clone.getMatrizCalibracaoBase()[1][1],
                    "A matriz do clone foi corrompida pela alteração no original!");
        }
    }

    @Nested
    @DisplayName("RegistrySensores")
    class RegistryTest {

        private RegistrySensores registry;

        @BeforeEach
        void setUp() {
            registry = new RegistrySensores();
            registry.registrar("SENSOR_UMIDADE_PADRAO", prototipo);
        }

        @Test
        @DisplayName("registry deve retornar clone, não o protótipo original")
        void registryDeveRetornarClone() {
            ConfiguracaoSensorIoT obtido = (ConfiguracaoSensorIoT) registry.obter("SENSOR_UMIDADE_PADRAO");

            assertNotSame(prototipo, obtido);
        }

        @Test
        @DisplayName("alteração no clone obtido do registry não deve afetar o protótipo armazenado")
        void alteracaoNoCloneNaoAfetaPrototipoDoRegistry() {
            ConfiguracaoSensorIoT clone1 = (ConfiguracaoSensorIoT) registry.obter("SENSOR_UMIDADE_PADRAO");
            clone1.setIdSensor("SENSOR-MODIFICADO");
            clone1.getMatrizCalibracaoBase()[0][0] = -1.0;

            ConfiguracaoSensorIoT clone2 = (ConfiguracaoSensorIoT) registry.obter("SENSOR_UMIDADE_PADRAO");

            assertEquals("SENSOR-001", clone2.getIdSensor());
            assertEquals(1.0, clone2.getMatrizCalibracaoBase()[0][0]);
        }

        @Test
        @DisplayName("obter chave inexistente deve lançar exceção")
        void obterChaveInexistenteDeveLancarExcecao() {
            assertThrows(IllegalArgumentException.class,
                    () -> registry.obter("SENSOR_QUE_NAO_EXISTE"));
        }
    }
}
