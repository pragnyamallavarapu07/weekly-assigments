import java.util.*;

class TrieNode {

    Map<Character, TrieNode> children = new HashMap<>();
    boolean isWord = false;
}

class AutocompleteSystem {

    TrieNode root = new TrieNode();
    HashMap<String, Integer> frequency = new HashMap<>();

    public void addQuery(String query) {

        frequency.put(query, frequency.getOrDefault(query, 0) + 1);

        TrieNode node = root;

        for (char c : query.toCharArray()) {
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);
        }

        node.isWord = true;
    }

    public List<String> search(String prefix) {

        TrieNode node = root;

        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c))
                return new ArrayList<>();
            node = node.children.get(c);
        }

        List<String> results = new ArrayList<>();
        dfs(node, prefix, results);

        results.sort((a, b) -> frequency.get(b) - frequency.get(a));

        return results.subList(0, Math.min(10, results.size()));
    }

    private void dfs(TrieNode node, String word, List<String> results) {

        if (node.isWord)
            results.add(word);

        for (char c : node.children.keySet()) {
            dfs(node.children.get(c), word + c, results);
        }
    }

    public static void main(String[] args) {

        AutocompleteSystem sys = new AutocompleteSystem();

        sys.addQuery("java tutorial");
        sys.addQuery("javascript");
        sys.addQuery("java download");

        System.out.println(sys.search("jav"));
    }
}