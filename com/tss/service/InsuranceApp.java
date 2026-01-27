package com.tss.service;

import com.tss.model.HealthInsurancePolicy;
import com.tss.model.LifeInsurancePolicy;
import com.tss.model.Policy;
import com.tss.model.VehicleInsurancePolicy;
import com.tss.util.InputUtil;

public class InsuranceApp {
    private static final int MAX_POLICIES=10;
    static Policy[] policies = new Policy[MAX_POLICIES];
    static int policyCount=0;
    static void main(String[] args) {
        while (true) {
            System.out.println("Welcome to Insurance System");
            System.out.println("1. Add Insurance Policy");
            System.out.println("2. Calculate and Display Premium");
            System.out.println("3. Apply for Policy Claim");
            System.out.println("4. Display Policy Details");
            System.out.println("5. Exit");

            int choice = InputUtil.readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    while (true) {
                        if (policyCount >= MAX_POLICIES) {
                            System.out.println("Policy limit reached");
                            break;
                        }
                        createPolicy();
                        if(!InputUtil.createNext()){
                            break;
                        }
                    }
                    break;

                case 2: calculatePremium();
                    break;

                case 3: applyClaim();
                    break;

                case 4: displayPolicy();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;
                default: System.out.println("Invalid choice");
            }
        }
    }

    private static void createPolicy() {
        System.out.println("Select policy type:");
        System.out.println("1. Life Insurance");
        System.out.println("2. Health Insurance");
        System.out.println("3. Vehicle Insurance");

        int policyChoice = InputUtil.readInt("Enter your choice: ");

        String policyName = InputUtil.readString("Enter policy holder name: ");
        double sumAssured = InputUtil.readDouble("Enter assured amount: ");
        int policyDuration = InputUtil.readInt("Enter policy duration: ");

        switch (policyChoice) {
            case 1:{
                int yearsCompleted = InputUtil.readInt("Enter years completed: ");
                policies[policyCount++] = new LifeInsurancePolicy(policyName,sumAssured,policyDuration,yearsCompleted);
            }break;
            case 2:{
                policies[policyCount++] = new HealthInsurancePolicy(policyName,sumAssured,policyDuration);
            }break;
            case 3:{
                boolean active = InputUtil.readBoolean("Is policy active ? ");
                policies[policyCount++] =  new VehicleInsurancePolicy(policyName,sumAssured,policyDuration,active);
            }break;
            default:System.out.println("Invalid policy type");
        }
    }

    private static Policy findPolicy() {
        if (policyCount == 0) {
            System.out.println("No policies available.");
            return null;
        }
        displayAvailablePolicyNumbers();

        while (true) {
            int policyNumber = InputUtil.readInt("Enter policy number: ");
            for (int i = 0; i < policyCount; i++) {
                if (policies[i] != null && policies[i].getPolicyNumber() == policyNumber) {
                    return policies[i];
                }
            }
            System.out.println("Invalid policy number. Try again.");
        }
    }

        private static void calculatePremium() {
        Policy policy = findPolicy();
        if (policy == null) {
            System.out.println("Invalid policy");
            return;
        }
        System.out.println("Annual Premium: " + policy.calculatePremium());
    }

    private static void applyClaim() {
        Policy policy = findPolicy();
        if (policy == null) {
            System.out.println("Invalid policy");
            return;
        }
        System.out.println(policy.processClaim()?"Claim Approved" : "Claim Rejected");
    }

    private static void displayPolicy() {
        Policy policy = findPolicy();
        if (policy == null) {
            System.out.println("Invalid policy");
            return;
        }
        policy.displayPolicy();
    }

    private static void displayAvailablePolicyNumbers() {
        if (policyCount == 0) {
            System.out.println("No policies available.");
            return;
        }
        System.out.println("Available Policy Numbers:");
        for (int i = 0; i < policyCount; i++) {
            System.out.println("- " + policies[i].getPolicyNumber());
        }
    }


}
