package esia;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        EnvironmentalAssessment environment = new EnvironmentalAssessment();
        SocialAssessment social = new SocialAssessment();
        RiskAssessment risk = new RiskAssessment();
        MitigationPlan mitigation = new MitigationPlan();
        ESIAReport report = new ESIAReport();

        System.out.println("======================================");
        System.out.println(" ENVIRONMENTAL & SOCIAL IMPACT");
        System.out.println("    ASSESSMENT MANAGEMENT SYSTEM");
        System.out.println("======================================");

        System.out.println("\nEnter Environmental Information:");

        System.out.print("Air Quality Index (AQI): ");
        double aqi = input.nextDouble();

        System.out.print("Water pH Level: ");
        double ph = input.nextDouble();

        System.out.print("Noise Level (dB): ");
        double noise = input.nextDouble();

        System.out.print("Soil Contamination Score (0-100): ");
        double soil = input.nextDouble();

        System.out.println("\nEnter Social Information:");

        System.out.print("Number of Jobs Created: ");
        int jobs = input.nextInt();

        System.out.print("Number of Affected Families: ");
        int families = input.nextInt();

        System.out.print("Is there any Public Health Risk? (true/false): ");
        boolean health = input.nextBoolean();

        System.out.print("Is Cultural Heritage Affected? (true/false): ");
        boolean heritage = input.nextBoolean();

        System.out.println("\nEnter Risk Scores (0-100):");

        System.out.print("Environmental Impact Score: ");
        int envScore = input.nextInt();

        System.out.print("Social Impact Score: ");
        int socialScore = input.nextInt();

        // Environmental Assessment
        String air = environment.assessAirQuality(aqi);
        String water = environment.assessWaterQuality(ph);
        String noiseResult = environment.assessNoisePollution(noise);
        String soilResult = environment.assessSoilPollution(soil);

        // Social Assessment
        String employment = social.assessEmployment(jobs);
        String community = social.assessCommunityImpact(families);
        String healthResult = social.assessPublicHealth(health);
        String heritageResult = social.assessCulturalHeritage(heritage);

        // Risk Assessment
        String envRisk = risk.assessEnvironmentalRisk(envScore);
        String socRisk = risk.assessSocialRisk(socialScore);

        String overallRisk = risk.assessOverallRisk(
                envScore, socialScore
        );

        // Mitigation Plan
        String envPlan = mitigation.environmentalMitigation(
                getRiskLevel(envScore)
        );

        String socPlan = mitigation.socialMitigation(
                getRiskLevel(socialScore)
        );

        String recommendations = mitigation.generalRecommendations();

        // Generate ESIA Report
        report.generateReport(
                air, water, noiseResult, soilResult,
                employment, community, healthResult, heritageResult,
                envRisk, socRisk, overallRisk,
                envPlan, socPlan, recommendations
        );

        input.close();
    }

    public static String getRiskLevel(int score) {

        if (score <= 30) {
            return "low";
        } else if (score <= 60) {
            return "moderate";
        } else {
            return "high";
        }
    }
}