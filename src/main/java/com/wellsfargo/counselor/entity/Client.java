package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class Client {

    @Id
    @GeneratedValue()
    private long clientId;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String dateOfBirth;

    @Column(nullable = false)
    private String riskTolerance; // LOW, MEDIUM, HIGH

    @Column(nullable = false)
    private String investmentGoal;

    @Column(nullable = false)
    private String clientSince;

    // RELASI DENGAN ADVISOR
    @ManyToOne
    @JoinColumn(name = "advisor_id", nullable = false)
    private Advisor advisor;

    // RELASI DENGAN PORTFOLIO
    @OneToOne(mappedBy = "client", cascade = CascadeType.ALL)
    private Portfolio portfolio;

    protected Client() {
    }

    public Client(String firstName, String lastName, String address, String phone,
                  String email, String dateOfBirth, String riskTolerance,
                  String investmentGoal, String clientSince, Advisor advisor) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.riskTolerance = riskTolerance;
        this.investmentGoal = investmentGoal;
        this.clientSince = clientSince;
        this.advisor = advisor;
    }

    // GETTERS
    public Long getClientId() {
        return clientId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getRiskTolerance() {
        return riskTolerance;
    }

    public String getInvestmentGoal() {
        return investmentGoal;
    }

    public String getClientSince() {
        return clientSince;
    }

    public Advisor getAdvisor() {
        return advisor;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    // SETTERS (tanpa setter untuk ID)
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setRiskTolerance(String riskTolerance) {
        this.riskTolerance = riskTolerance;
    }

    public void setInvestmentGoal(String investmentGoal) {
        this.investmentGoal = investmentGoal;
    }

    public void setClientSince(String clientSince) {
        this.clientSince = clientSince;
    }

    public void setAdvisor(Advisor advisor) {
        this.advisor = advisor;
    }

    public void setPortfolio(Portfolio portfolio) {
        this.portfolio = portfolio;
    }
}