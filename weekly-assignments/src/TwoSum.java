import java.util.*;

class Transaction {

    int id;
    int amount;
    String merchant;

    Transaction(int id, int amount, String merchant) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
    }
}

class FraudDetector {

    public List<int[]> twoSum(List<Transaction> tx, int target) {

        HashMap<Integer, Transaction> map = new HashMap<>();
        List<int[]> result = new ArrayList<>();

        for (Transaction t : tx) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {
                result.add(new int[]{map.get(complement).id, t.id});
            }

            map.put(t.amount, t);
        }

        return result;
    }

    public static void main(String[] args) {

        List<Transaction> list = new ArrayList<>();

        list.add(new Transaction(1, 500, "StoreA"));
        list.add(new Transaction(2, 300, "StoreB"));
        list.add(new Transaction(3, 200, "StoreC"));

        FraudDetector fd = new FraudDetector();

        List<int[]> pairs = fd.twoSum(list, 500);

        for (int[] p : pairs)
            System.out.println(p[0] + " " + p[1]);
    }
}