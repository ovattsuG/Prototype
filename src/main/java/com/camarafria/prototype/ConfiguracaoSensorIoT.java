package com.camarafria.prototype;

import java.util.Arrays;

/**
 * Protótipo concreto: configuração completa de um sensor IoT.
 *
 * Contém atributos "pesados/padrão" (compartilhados entre sensores do mesmo tipo)
 * e atributos "específicos" (únicos por sensor na malha).
 *
 * Utiliza copy constructor para garantir deep copy da matriz de calibração.
 */
public class ConfiguracaoSensorIoT implements PrototipoSensor {

    // --- Atributos pesados/padrão (custosos de inicializar) ---
    private final String brokerMqtt;
    private final double[][] matrizCalibracaoBase;
    private final long intervaloLeituraMs;

    // --- Atributos específicos do sensor ---
    private String idSensor;
    private double posicaoX;
    private double posicaoY;

    public ConfiguracaoSensorIoT(String brokerMqtt, double[][] matrizCalibracaoBase,
                                  long intervaloLeituraMs, String idSensor,
                                  double posicaoX, double posicaoY) {
        this.brokerMqtt = brokerMqtt;
        this.matrizCalibracaoBase = copiarMatriz(matrizCalibracaoBase);
        this.intervaloLeituraMs = intervaloLeituraMs;
        this.idSensor = idSensor;
        this.posicaoX = posicaoX;
        this.posicaoY = posicaoY;
    }

    /**
     * Copy constructor — realiza deep copy de todos os campos,
     * incluindo a matriz de calibração (objeto mutável).
     */
    private ConfiguracaoSensorIoT(ConfiguracaoSensorIoT outro) {
        this.brokerMqtt = outro.brokerMqtt;
        this.matrizCalibracaoBase = copiarMatriz(outro.matrizCalibracaoBase);
        this.intervaloLeituraMs = outro.intervaloLeituraMs;
        this.idSensor = outro.idSensor;
        this.posicaoX = outro.posicaoX;
        this.posicaoY = outro.posicaoY;
    }

    @Override
    public PrototipoSensor clonar() {
        return new ConfiguracaoSensorIoT(this);
    }

    // --- Getters ---

    public String getBrokerMqtt() {
        return brokerMqtt;
    }

    public double[][] getMatrizCalibracaoBase() {
        return matrizCalibracaoBase;
    }

    public long getIntervaloLeituraMs() {
        return intervaloLeituraMs;
    }

    public String getIdSensor() {
        return idSensor;
    }

    public double getPosicaoX() {
        return posicaoX;
    }

    public double getPosicaoY() {
        return posicaoY;
    }

    // --- Setters (apenas atributos específicos) ---

    public void setIdSensor(String idSensor) {
        this.idSensor = idSensor;
    }

    public void setPosicaoX(double posicaoX) {
        this.posicaoX = posicaoX;
    }

    public void setPosicaoY(double posicaoY) {
        this.posicaoY = posicaoY;
    }

    // --- Utilitário ---

    private static double[][] copiarMatriz(double[][] original) {
        double[][] copia = new double[original.length][];
        for (int i = 0; i < original.length; i++) {
            copia[i] = Arrays.copyOf(original[i], original[i].length);
        }
        return copia;
    }

    @Override
    public String toString() {
        return "ConfiguracaoSensorIoT{" +
                "idSensor='" + idSensor + '\'' +
                ", broker='" + brokerMqtt + '\'' +
                ", intervalo=" + intervaloLeituraMs + "ms" +
                ", posicao=(" + posicaoX + ", " + posicaoY + ")" +
                ", matrizCalibração=" + Arrays.deepToString(matrizCalibracaoBase) +
                '}';
    }
}
