package com.example.demo.enums;

public enum Language {
    pt_BR("pt-BR"),
    en("en"),
    es("es");

    private String value;

    Language(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
