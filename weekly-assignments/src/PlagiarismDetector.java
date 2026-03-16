import java.util.*;

class PlagiarismDetector {

    private HashMap<String, Set<String>> index = new HashMap<>();
    private int N = 5;

    public void addDocument(String docId, String text) {

        String[] words = text.split(" ");

        for (int i = 0; i <= words.length - N; i++) {

            StringBuilder ngram = new StringBuilder();

            for (int j = 0; j < N; j++) {
                ngram.append(words[i + j]).append(" ");
            }

            String key = ngram.toString().trim();

            index.putIfAbsent(key, new HashSet<>());
            index.get(key).add(docId);
        }
    }

    public Map<String, Integer> analyze(String text) {

        Map<String, Integer> matches = new HashMap<>();

        String[] words = text.split(" ");

        for (int i = 0; i <= words.length - N; i++) {

            String key = String.join(" ",
                    Arrays.copyOfRange(words, i, i + N));

            if (index.containsKey(key)) {

                for (String doc : index.get(key)) {
                    matches.put(doc, matches.getOrDefault(doc, 0) + 1);
                }
            }
        }

        return matches;
    }

    public static void main(String[] args) {

        PlagiarismDetector pd = new PlagiarismDetector();

        pd.addDocument("essay_092",
                "data structures and algorithms are very important in computer science");

        Map<String, Integer> result =
                pd.analyze("data structures and algorithms are very useful");

        System.out.println(result);
    }
}