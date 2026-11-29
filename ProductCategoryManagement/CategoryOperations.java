import java.util.HashSet;

public class CategoryOperations {

    HashSet<String> categories = new HashSet<>();

    void addCategory(String category) {
        categories.add(category);
        System.out.println("Category added successfully");
    }

    void displayCategories() {
        System.out.println("Unique Product Categories:");

        for (String category : categories) {
            System.out.println(category);
        }
    }

    void searchCategory(String category) {
        if (categories.contains(category)) {
            System.out.println("Category exists");
        } else {
            System.out.println("Category not found");
        }
    }

    void removeCategory(String category) {
        if (categories.remove(category)) {
            System.out.println("Category removed successfully");
        } else {
            System.out.println("Category not found");
        }
    }

    void displaySize() {
        System.out.println("Total Unique Categories: " + categories.size());
    }
}