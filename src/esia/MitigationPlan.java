package esia;

public class MitigationPlan {

    // Environmental Mitigation
    public String environmentalMitigation(String risk) {

        switch (risk.toLowerCase()) {

            case "high":
                return "Implement strict pollution control, "
                        + "environmental monitoring and restoration.";

            case "moderate":
                return "Introduce regular environmental monitoring "
                        + "and preventive measures.";

            case "low":
                return "Maintain existing environmental protection measures.";

            default:
                return "Invalid environmental risk level.";
        }
    }

    // Social Mitigation
    public String socialMitigation(String risk) {

        switch (risk.toLowerCase()) {

            case "high":
                return "Conduct community consultation, "
                        + "provide compensation where applicable "
                        + "and establish grievance mechanisms.";

            case "moderate":
                return "Improve community engagement and "
                        + "monitor social impacts.";

            case "low":
                return "Continue community engagement "
                        + "and regular social monitoring.";

            default:
                return "Invalid social risk level.";
        }
    }

    // General Recommendations
    public String generalRecommendations() {

        return "Follow environmental regulations, "
                + "protect local communities and "
                + "promote sustainable development.";
    }
}
