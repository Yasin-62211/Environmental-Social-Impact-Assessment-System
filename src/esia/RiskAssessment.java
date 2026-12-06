package esia;

public class RiskAssessment {

    // Environmental Risk
    public String assessEnvironmentalRisk(int impactScore) {

        if (impactScore <= 30) {
            return "Low Environmental Risk";
        } else if (impactScore <= 60) {
            return "Moderate Environmental Risk";
        } else {
            return "High Environmental Risk";
        }
    }

    // Social Risk
    public String assessSocialRisk(int impactScore) {

        if (impactScore <= 30) {
            return "Low Social Risk";
        } else if (impactScore <= 60) {
            return "Moderate Social Risk";
        } else {
            return "High Social Risk";
        }
    }

    // Overall Project Risk
    public String assessOverallRisk(int environmentalScore, int socialScore) {

        int totalScore = (environmentalScore + socialScore) / 2;

        if (totalScore <= 30) {
            return "LOW RISK";
        } else if (totalScore <= 60) {
            return "MODERATE RISK";
        } else {
            return "HIGH RISK";
        }
    }
}