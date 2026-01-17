package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue()
    private long portfolioId;

    @Column(nullable = false)
    private String portfolioName;

    @Column(nullable = false)
    private String createdDate;

    @Column(nullable = false)
    private String lastUpdated;

    @Column(nullable = false)
    private double totalValue;

    // RELASI DENGAN CLIENT
    @OneToOne
    @JoinColumn(name = "client_id", nullable = false, unique = true)
    private Client client;

    // RELASI DENGAN SECURITY
    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL)
    private List<Security> securities = new ArrayList<>();

    protected Portfolio() {
    }

    public Portfolio(String portfolioName, String createdDate, Client client) {
        this.portfolioName = portfolioName;
        this.createdDate = createdDate;
        this.lastUpdated = createdDate;
        this.totalValue = 0.0;
        this.client = client;
    }

    // GETTERS
    public Long getPortfolioId() {
        return portfolioId;
    }

    public String getPortfolioName() {
        return portfolioName;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }

    public double getTotalValue() {
        return totalValue;
    }

    public Client getClient() {
        return client;
    }

    public List<Security> getSecurities() {
        return securities;
    }

    // SETTERS (tanpa setter untuk ID)
    public void setPortfolioName(String portfolioName) {
        this.portfolioName = portfolioName;
        this.lastUpdated = java.time.LocalDate.now().toString();
    }

    public void setLastUpdated(String lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public void setTotalValue(double totalValue) {
        this.totalValue = totalValue;
        this.lastUpdated = java.time.LocalDate.now().toString();
    }

    public void setClient(Client client) {
        this.client = client;
        this.lastUpdated = java.time.LocalDate.now().toString();
    }

    public void setSecurities(List<Security> securities) {
        this.securities = securities;
        this.lastUpdated = java.time.LocalDate.now().toString();
    }

    // HELPER METHOD
    public void addSecurity(Security security) {
        securities.add(security);
        security.setPortfolio(this);
        this.lastUpdated = java.time.LocalDate.now().toString();
    }
}