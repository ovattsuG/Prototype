package com.camarafria.prototype;

/**
 * Interface do Padrão Prototype para sensores da Câmara Fria Inteligente.
 * Define o contrato de clonagem para configurações de sensores IoT.
 */
public interface PrototipoSensor {

    PrototipoSensor clonar();
}
