package com.tss.model;

import java.util.Random;

public abstract class Policy {
    private int policyNumber,policyDuration;
    private String policyName;
    private double sumAssured;

    public Policy(String policyName,double sumAssured,int policyDuration){
        this.policyName=policyName;
        this.sumAssured =sumAssured;
        this.policyDuration=policyDuration;
    }

    public int getPolicyNumber() {
        return policyNumber;
    }
    public void setPolicyNumber(int policyNumber) {
        Random rand = new Random();
        this.policyNumber = rand.nextInt(100_000_000);
    }
    public int getPolicyDuration() {
        return policyDuration;
    }
    public void setPolicyDuration(int policyDuration) {
        this.policyDuration = policyDuration;
    }
    public String getPolicyName() {
        return policyName;
    }
    public void setPolicyName(String policyName) {
        this.policyName = policyName;
    }
    public double getSumAssured() {
        return sumAssured;
    }
    public void setSumAssured(double sumAssured) {
        this.sumAssured = sumAssured;
    }

    public void displayPolicy(){
        System.out.println("Policy Number: "+policyNumber);
        System.out.println("Policy Name: "+policyName);
        System.out.println("Policy Price: "+ sumAssured);
        System.out.println("Policy Duration: "+policyDuration);

    }

    public abstract  double calculatePremium();
    public abstract boolean processClaim();
}
