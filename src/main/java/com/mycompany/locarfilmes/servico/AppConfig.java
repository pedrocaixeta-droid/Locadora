/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.locarfilmes.servico;

/**
 *
 * @author thall
 */
public final class AppConfig {

    private AppConfig() {
    }

    public static String get(String chave, String padrao) {
        String valor = System.getenv(chave);
        if (valor == null || valor.isBlank()) {
            valor = System.getProperty(chave);
        }
        return (valor == null || valor.isBlank()) ? padrao : valor.trim();
    }
}
