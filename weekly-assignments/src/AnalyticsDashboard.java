import java.util.*;

class AnalyticsDashboard {

    HashMap<String, Integer> pageViews = new HashMap<>();
    HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();
    HashMap<String, Integer> sourceCount = new HashMap<>();

    public void processEvent(String url, String userId, String source) {

        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        uniqueVisitors.putIfAbsent(url, new HashSet<>());
        uniqueVisitors.get(url).add(userId);

        sourceCount.put(source, sourceCount.getOrDefault(source, 0) + 1);
    }

    public void getDashboard() {

        System.out.println("Top Pages:");

        PriorityQueue<Map.Entry<String, Integer>> pq =
                new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        pq.addAll(pageViews.entrySet());

        for (int i = 0; i < 10 && !pq.isEmpty(); i++) {

            Map.Entry<String, Integer> e = pq.poll();

            System.out.println(
                    e.getKey() +
                            " - " + e.getValue() +
                            " views (" +
                            uniqueVisitors.get(e.getKey()).size() +
                            " unique)"
            );
        }

        System.out.println("\nTraffic Sources:");

        for (String s : sourceCount.keySet()) {
            System.out.println(s + " : " + sourceCount.get(s));
        }
    }

    public static void main(String[] args) {

        AnalyticsDashboard ad = new AnalyticsDashboard();

        ad.processEvent("/article/breaking-news", "user1", "google");
        ad.processEvent("/article/breaking-news", "user2", "facebook");
        ad.processEvent("/sports/championship", "user3", "google");

        ad.getDashboard();
    }
}