import java.util.*;

class MultiLevelCache {

    private int L1_SIZE = 10000;

    private LinkedHashMap<String, String> L1 =
            new LinkedHashMap<>(16, 0.75f, true) {

                protected boolean removeEldestEntry(Map.Entry eldest) {
                    return size() > L1_SIZE;
                }
            };

    private HashMap<String, String> L2 = new HashMap<>();
    private HashMap<String, Integer> accessCount = new HashMap<>();

    public String getVideo(String id) {

        if (L1.containsKey(id)) {
            System.out.println("L1 HIT");
            return L1.get(id);
        }

        if (L2.containsKey(id)) {

            System.out.println("L2 HIT");

            promote(id);

            return L2.get(id);
        }

        System.out.println("L3 Database HIT");

        String data = fetchFromDB(id);

        L2.put(id, data);

        return data;
    }

    private void promote(String id) {

        int count = accessCount.getOrDefault(id, 0) + 1;
        accessCount.put(id, count);

        if (count > 3) {
            L1.put(id, L2.get(id));
        }
    }

    private String fetchFromDB(String id) {
        return "VideoData_" + id;
    }

    public static void main(String[] args) {

        MultiLevelCache cache = new MultiLevelCache();

        cache.getVideo("video123");
        cache.getVideo("video123");
        cache.getVideo("video123");
        cache.getVideo("video123");
    }
}