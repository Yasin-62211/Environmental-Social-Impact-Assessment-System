package esia;

public class ESIAReport {

    public void generateReport(
            String airQuality,
            String waterQuality,
            String noiseLevel,
            String soilQuality,
            String employment,
            String community,
            String health,
            String heritage,
            String environmentalRisk,
            String socialRisk,
            String overallRisk,
            String environmentalPlan,
            String socialPlan,
            String recommendations) {

        System.out.println("\n==========================================");
        System.out.println("       ESIA ASSESSMENT REPORT");
        System.out.println("==========================================");

        System.out.println("\n--- ENVIRONMENTAL ASSESSMENT ---");
        System.out.println("Air Quality: " + airQuality);
        System.out.println("Water Quality: " + waterQuality);
        System.out.println("Noise Level: " + noiseLevel);
        System.out.println("Soil Quality: " + soilQuality);

        System.out.println("\n--- SOCIAL ASSESSMENT ---");
        System.out.println("Employment: " + employment);
        System.out.println("Community Impact: " + community);
        System.out.println("Public Health: " + health);
        System.out.println("Cultural Heritage: " + heritage);

        System.out.println("\n--- RISK ASSESSMENT ---");
        System.out.println("Environmental Risk: " + environmentalRisk);
        System.out.println("Social Risk: " + socialRisk);
        System.out.println("Overall Risk: " + overallRisk);

        System.out.println("\n--- MITIGATION PLAN ---");
        System.out.println("Environmental: " + environmentalPlan);
        System.out.println("Social: " + socialPlan);

        System.out.println("\n--- RECOMMENDATIONS ---");
        System.out.println(recommendations);

        System.out.println("\n==========================================");
        System.out.println("       END OF ESIA REPORT");
        System.out.println("==========================================");
    }
}