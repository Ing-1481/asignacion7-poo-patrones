package com.ecommerce.config;

public class ConfiguracionSistema {
    // Atributos de configuración (ejemplo)
    private final String dbURL;
    private final String dbUser;
    private final String dbPassword;
    private final String uiTheme;

    // Constructor privado (para que nadie pueda crear objetos directamente)
    private ConfiguracionSistema() {
        // Valores de ejemplo
        this.dbURL = "jdbc:h2:mem:tiendavirtual"; 
        this.dbUser = "sa";
        this.dbPassword = "";
        this.uiTheme = "light";
    }

    // Clase estática interna que guarda la única instancia
    private static class Holder {
        private static final ConfiguracionSistema INSTANCE = new ConfiguracionSistema();
    }

    // Método público para obtener la instancia
    public static ConfiguracionSistema getInstancia() {
        return Holder.INSTANCE;
    }

    // Getters
    public String getDbURL() { return dbURL; }
    public String getDbUser() { return dbUser; }
    public String getDbPassword() { return dbPassword; }
    public String getUiTheme() { return uiTheme; }
}
