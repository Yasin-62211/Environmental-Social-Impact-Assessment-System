package esia;

public class SocialAssessment {

    // Employment Impact Assessment
    public String assessEmployment(int jobsCreated) {

        if (jobsCreated >= 100) {
            return "High Positive Employment Impact";
        } else if (jobsCreated >= 50) {
            return "Moderate Positive Employment Impact";
        } else {
            return "Low Employment Impact";
        }
    }

    // Community Impact Assessment
    public String assessCommunityImpact(int affectedFamilies) {

        if (affectedFamilies == 0) {
            return "No Direct Community Displacement";
        } else if (affectedFamilies <= 20) {
            return "Moderate Community Impact";
        } else {
            return "High Community Impact";
        }
    }

    // Public Health Impact Assessment
    public String assessPublicHealth(boolean healthRisk) {

        if (healthRisk) {
            return "Potential Public Health Risk Identified";
        } else {
            return "No Major Health Risk Identified";
        }
    }

    // Cultural Heritage Assessment
    public String assessCulturalHeritage(boolean heritageAffected) {

        if (heritageAffected) {
            return "Cultural Heritage Protection Required";
        } else {
            return "No Direct Cultural Heritage Impact";
        }
    }
}