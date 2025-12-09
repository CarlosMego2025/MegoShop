/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.config;

/**
 *
 * @author CARLOS
 */
 

public class AppConfig {
    // Singleton instance
    private static AppConfig instance;
    
    // Configuración de la aplicación
    private String appName = "MegoShop Sistema de Ventas";
    private String version = "1.0.0";
    private String defaultCurrency = "PEN";
    private Double igvRate = 0.18; // 18%
    private String companyName = "MegoShop E.I.R.L.";
    private String companyRuc = "20123456789";
    
    // Constructor privado
    private AppConfig() {
        // Prevenir instanciación externa
    }
    
    // Método para obtener la instancia única
    public static synchronized AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }
    
    // Getters y Setters
    public String getAppName() {
        return appName;
    }
    
    public void setAppName(String appName) {
        this.appName = appName;
    }
    
    public String getVersion() {
        return version;
    }
    
    public void setVersion(String version) {
        this.version = version;
    }
    
    public String getDefaultCurrency() {
        return defaultCurrency;
    }
    
    public void setDefaultCurrency(String defaultCurrency) {
        this.defaultCurrency = defaultCurrency;
    }
    
    public Double getIgvRate() {
        return igvRate;
    }
    
    public void setIgvRate(Double igvRate) {
        this.igvRate = igvRate;
    }
    
    public String getCompanyName() {
        return companyName;
    }
    
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    
    public String getCompanyRuc() {
        return companyRuc;
    }
    
    public void setCompanyRuc(String companyRuc) {
        this.companyRuc = companyRuc;
    }
    
    // Método de utilidad
    public void printConfig() {
        System.out.println("=== Configuración de la Aplicación ===");
        System.out.println("Aplicación: " + appName + " v" + version);
        System.out.println("Empresa: " + companyName + " RUC: " + companyRuc);
        System.out.println("Moneda: " + defaultCurrency);
        System.out.println("IGV: " + (igvRate * 100) + "%");
    }
}