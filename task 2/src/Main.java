public class Main {
    public static void main(String[] args) {
        // Opret og test en kunde (korrekt syntax)
        Customer customer1 = new Customer("Altina", "Osmani", "AltinaOsmani19");
        System.out.println("Customer created: " + customer1);

        // Opret en Cafe.java og indlæs menuen
        Cafe cafe = new Cafe();
        cafe.loadMenuData();

        // Print menuen
        System.out.println("\nCoffee Menu:");
        for (String coffee : cafe.getCoffeeMenu()) {
            System.out.println(coffee);
        }
    }
}