import java.util.*;

public class AnalyticsSystem {

    private Map<String, Integer> pageViews;
    private Map<String, Set<String>> uniqueVisitors;
    private Map<String, Integer> trafficSources;

    public AnalyticsSystem() {
        pageViews = new HashMap<>();
        uniqueVisitors = new HashMap<>();
        trafficSources = new HashMap<>();
    }

    // Process a page view event
    public void processEvent(String url, String userId, String source) {

        // Count page views
        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        // Track unique visitors
        uniqueVisitors.putIfAbsent(url, new HashSet<>());
        uniqueVisitors.get(url).add(userId);

        // Count traffic source
        trafficSources.put(source,
                trafficSources.getOrDefault(source, 0) + 1);
    }

    // Get Top 10 pages
    public void getTopPages() {

        PriorityQueue<Map.Entry<String, Integer>> pq =
                new PriorityQueue<>(
                        (a, b) -> b.getValue() - a.getValue()
                );

        pq.addAll(pageViews.entrySet());

        System.out.println("\n--- Top Pages ---");

        int count = 0;

        while (!pq.isEmpty() && count < 10) {

            Map.Entry<String, Integer> entry = pq.poll();

            String url = entry.getKey();
            int views = entry.getValue();
            int unique = uniqueVisitors.get(url).size();

            System.out.println((count + 1) + ". " + url +
                    " - " + views + " views (" +
                    unique + " unique)");

            count++;
        }
    }

    // Show traffic source distribution
    public void getTrafficSources() {

        int total = trafficSources.values()
                .stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println("\n--- Traffic Sources ---");

        for (String source : trafficSources.keySet()) {

            int count = trafficSources.get(source);
            double percentage = (count * 100.0) / total;

            System.out.println(source + ": " +
                    String.format("%.2f", percentage) + "%");
        }
    }
}