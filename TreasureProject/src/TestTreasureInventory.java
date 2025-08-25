public class TestTreasureInventory {
    public static void main(String[] args) {

        TreasureInventory inventory = new TreasureInventory();

        inventory.addTreasure(new Treasure(1, "Golden Amulet", 100));
        inventory.addTreasure(new Treasure(2, "Silver Ring", 50));
        inventory.addTreasure(new Treasure(3, "Emerald Necklace", 200));
        inventory.addTreasure(new Treasure(3, "Amethyst Earrings ", 200));
        inventory.addTreasure(new Treasure(3, "Diamond Stone", 200));


        System.out.println("\n=== Find Treasure ===");
        Treasure found = inventory.findTreasure(2);
        if (found != null) {
            System.out.println("Found: " + found);
        } else {
            System.out.println("Treasure could not found!");
        }


        inventory.removeTreasure(2);
        inventory.printInventory();


        Treasure checkRemoved = inventory.findTreasure(2);
        if (checkRemoved != null) {
            System.out.println("Found: " + checkRemoved);
        } else {
            System.out.println("Treasure not found (as expected)!");
        }

        System.out.println("\n=== Final Inventory ===");
        inventory.printInventory();
    }


}
