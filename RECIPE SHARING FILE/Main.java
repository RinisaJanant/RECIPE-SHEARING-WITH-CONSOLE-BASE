import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        ChefCategory chef = new ChefCategory();
        chef.setLevelName("Master Chef");
        chef.setRecipesCount(25);
        chef.setRewardBadge("Golden Spoon 🏆");

        User u = new User();
        u.setUsername("Rinisa");
        u.setEmail("rinisa@email.com");
        u.setPassword("mySecret2026");
        u.setCategory(chef);

        Item item1 = new Item();
        item1.setItemName("Basmati Rice");
        item1.setQuantity("500g");

        Item item2 = new Item();
        item2.setItemName("Chicken");
        item2.setQuantity("1 kg");

        Item item3 = new Item();
        item3.setItemName("Ghee");
        item3.setQuantity("4 Tablespoons");

        List<Item> myItems = new ArrayList<>();
        myItems.add(item1);
        myItems.add(item2);
        myItems.add(item3);

        Recipe r = new Recipe();
        r.setName("Chicken Biryani");
        r.setDescription("Spicy and delicious traditional biryani");
        r.setPrepTimeMinutes(20);
        r.setCookingTimeMinutes(50);
        r.setRecipeType("Non-Veg");
        r.setCalories(650);
        r.setDifficultyLevel("Medium");
        r.setRecipeItems(myItems);

        System.out.println("=== USER PROFILE ===");
        System.out.println("Username: " + u.getUsername());

        System.out.println("\n=== RECIPE DETAILS ===");
        System.out.println("Recipe Name: " + r.getName()); 
        System.out.println("Description: " + r.getDescription());

        System.out.println("\n=== INGREDIENTS LIST (ITEMS) ===");
        for (Item singleItem : r.getRecipeItems()) {
            System.out.println("- " + singleItem.getItemName() + " (" + singleItem.getQuantity() + ")");
        }
    }
}