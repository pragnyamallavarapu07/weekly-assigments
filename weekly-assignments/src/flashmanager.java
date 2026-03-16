import java.util.*;

class FlashSaleInventory {

    private HashMap<String, Integer> stock = new HashMap<>();
    private HashMap<String, Queue<Integer>> waitingList = new HashMap<>();

    public void addProduct(String productId, int quantity) {
        stock.put(productId, quantity);
        waitingList.put(productId, new LinkedList<>());
    }

    public synchronized String purchaseItem(String productId, int userId) {

        int currentStock = stock.getOrDefault(productId, 0);

        if (currentStock > 0) {

            stock.put(productId, currentStock - 1);
            return "Success, remaining stock: " + (currentStock - 1);

        } else {

            waitingList.get(productId).add(userId);
            int position = waitingList.get(productId).size();

            return "Added to waiting list, position #" + position;
        }
    }

    public int checkStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }

    public static void main(String[] args) {

        FlashSaleInventory inv = new FlashSaleInventory();

        inv.addProduct("IPHONE15_256GB", 2);

        System.out.println(inv.purchaseItem("IPHONE15_256GB", 123));
        System.out.println(inv.purchaseItem("IPHONE15_256GB", 456));
        System.out.println(inv.purchaseItem("IPHONE15_256GB", 789));
    }
}