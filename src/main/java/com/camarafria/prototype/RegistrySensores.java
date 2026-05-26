package com.camarafria.prototype;

import java.util.HashMap;
import java.util.Map;

/**
 * Registry de protótipos pré-configurados.
 *
 * Armazena configurações-base de sensores e fornece clones sob demanda,
 * evitando a re-inicialização custosa de parâmetros de rede e calibração.
 */
public class RegistrySensores {

    private final Map<String, PrototipoSensor> prototipos = new HashMap<>();

    public void registrar(String chave, PrototipoSensor prototipo) {
        prototipos.put(chave, prototipo);
    }

    /**
     * Retorna um clone do protótipo registrado com a chave informada.
     *
     * @throws IllegalArgumentException se a chave não estiver registrada
     */
    public PrototipoSensor obter(String chave) {
        PrototipoSensor prototipo = prototipos.get(chave);
        if (prototipo == null) {
            throw new IllegalArgumentException(
                    "Protótipo não encontrado para a chave: " + chave);
        }
        return prototipo.clonar();
    }
}
