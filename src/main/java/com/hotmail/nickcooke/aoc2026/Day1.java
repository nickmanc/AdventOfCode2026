package com.hotmail.nickcooke.aoc2026;

import java.util.*;

public class Day1 extends AoCSolution {

    public static void main(String[] args) {
        Day1 day1 = new Day1();
        day1.getInput();
        day1.part1Timed();
        day1.part2Timed();
    }

    @Override
    void part1() {
        List<InventoryItem> inventoryItems = getInventoryItems();
        System.out.println(inventoryItems.get(0).id * inventoryItems.get(1).id * inventoryItems.get(2).id);
    }

    @Override
    void part2() {
        List<InventoryItem> inventoryItems = getInventoryItems();
        Collections.reverse(inventoryItems);
        System.out.println(inventoryItems.get(0).id * inventoryItems.get(1).id * inventoryItems.get(2).id);
    }

    private List<InventoryItem> getInventoryItems() {
        Map<Integer,Integer> inventory = new HashMap<>();
        for (String line : inputLines) {
            Integer id = Integer.parseInt(line);
            inventory.put(id, inventory.getOrDefault(id,0)+1);
        }
        List<InventoryItem> inventoryItems = new ArrayList<>();
        for (Map.Entry<Integer,Integer> entry : inventory.entrySet()) {
            inventoryItems.add(new InventoryItem(entry.getKey(),entry.getValue()));
        }
        inventoryItems.sort((o1, o2) -> Integer.compare(o2.count, o1.count));
        return inventoryItems;
    }

    record InventoryItem (int id, int count){}
}

