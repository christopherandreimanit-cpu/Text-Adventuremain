package game;

import java.util.ArrayList;

public class Inventory {

    public ArrayList<String> items = new ArrayList<>();

    // ================= ADD ITEM =================
    public void addItem(String item) {
        items.add(item);
    }

    // ================= CLEAR =================
    public void clear() {
        items.clear();
    }

    // ================= CLEAN DISPLAY STRING =================
    public String getItems() {

        if (items.isEmpty()) {
            return "Inventory: Empty";
        }

        StringBuilder sb = new StringBuilder("Inventory:\n");

        ArrayList<String> shown = new ArrayList<>();

        for (String item : items) {

            // prevents duplicate visual spam
            if (!shown.contains(item)) {
                sb.append("• ").append(item).append("\n");
                shown.add(item);
            }
        }

        return sb.toString();
    }
}