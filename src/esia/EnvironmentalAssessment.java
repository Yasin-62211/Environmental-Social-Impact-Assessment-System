package esia;

public class EnvironmentalAssessment {

    // Air Quality Assessment
    public String assessAirQuality(double aqi) {

        if (aqi <= 50) {
            return "Good Air Quality";
        } else if (aqi <= 100) {
            return "Moderate Air Quality";
        } else if (aqi <= 150) {
            return "Unhealthy for Sensitive Groups";
        } else if (aqi <= 200) {
            return "Unhealthy Air Quality";
        } else {
            return "Very Unhealthy Air Quality";
        }
    }

    // Water Quality Assessment
    public String assessWaterQuality(double ph) {

        if (ph >= 6.5 && ph <= 8.5) {
            return "Acceptable pH Range";
        } else {
            return "Potential Water Quality Concern";
        }
    }

    // Noise Pollution Assessment
    public String assessNoisePollution(double noise) {

        if (noise <= 55) {
            return "Low Noise Level";
        } else if (noise <= 70) {
            return "Moderate Noise Level";
        } else {
            return "High Noise Pollution";
        }
    }

    // Soil Pollution Assessment
    public String assessSoilPollution(double score) {

        if (score <= 30) {
            return "Low Soil Contamination";
        } else if (score <= 60) {
            return "Moderate Soil Contamination";
        } else {
            return "High Soil Contamination";
        }
    }
}
