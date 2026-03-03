public class AnalyticsMain {

    public static void main(String[] args) {

        AnalyticsSystem analytics = new AnalyticsSystem();

        // Simulate traffic
        analytics.processEvent("/article/breaking-news", "user1", "Google");
        analytics.processEvent("/article/breaking-news", "user2", "Facebook");
        analytics.processEvent("/article/breaking-news", "user1", "Google");
        analytics.processEvent("/sports/championship", "user3", "Direct");
        analytics.processEvent("/sports/championship", "user4", "Google");
        analytics.processEvent("/sports/championship", "user5", "Google");
        analytics.processEvent("/tech/new-phone", "user6", "Facebook");
        analytics.processEvent("/tech/new-phone", "user7", "Direct");

        // Display dashboard
        analytics.getTopPages();
        analytics.getTrafficSources();
    }
}