/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q5;

import java.util.*;

/**
 *
 * @author root
 */
class CategoryTree {

    int id;
    String name;
    Integer parentId;

    public CategoryTree(int id, String name, Integer parentId) {
        this.id = id;
        this.name = name;
        this.parentId = parentId;
    }
}

public class Category {

    public static void main(String[] args) {
        List<CategoryTree> categories = Arrays.asList(
                new CategoryTree(1, "Clothing", null),
                new CategoryTree(2, "Male Clothing", 1),
                new CategoryTree(3, "Female Clothing", 1),
                new CategoryTree(4, "Shirts", 2),
                new CategoryTree(6, "Trousers", 2),
                new CategoryTree(7, "Gowns", 3),
                new CategoryTree(8, "Silk Dress Material", 5),
                new CategoryTree(9, "T-Shirts", 4),
                new CategoryTree(10, "Full-Arm Shirts", 4),
                new CategoryTree(11, "Patiala-Dress", 5)
        );

        // 2. Map children to their Parent IDs for fast lookup
        Map<Integer, List<CategoryTree>> lookupMap = new HashMap<>();
        for (CategoryTree c : categories) {
            lookupMap.computeIfAbsent(c.parentId, k -> new ArrayList<>()).add(c);
        }

        // 3. Start printing from the root (parent null)
        System.out.println("Category Hierarchy:");
        printHierarchy(lookupMap, null, 0);

    }

    private static void printHierarchy(Map<Integer, List<CategoryTree>> lookupMap, Integer parentId, int level) {
        List<CategoryTree> children = lookupMap.get(parentId);

        if (children == null) {
            return; // Base case: no more children
        }
        for (CategoryTree child : children) {
            // Create indentation based on level
            String indent = "  ".repeat(level);
            System.out.println(indent + "|-- " + child.name);

            // Recursive call: find children of the current category
            printHierarchy(lookupMap, child.id, level + 1);

        }
    }
}
