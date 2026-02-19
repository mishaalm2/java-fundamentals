public class PricedProductDemo {
    public static void main(String[] args) {

        PricedProduct<String, Double> product1 = new PricedProduct<>("Apple", 0.50);
        PricedProduct<String, Integer> product2 = new PricedProduct<>("Ticket", 25);


        System.out.println("\n---GROCERY STORE---");
        System.out.println("purchased items: ");

        System.out.println("Item 1: " + product1.getItem());
        System.out.println("price: "+ product1.getPrice());

        System.out.println("\n------------------------------");

        System.out.println("\n---Movie Cinema---");
        System.out.println("Welcome to the cinema! ");
        System.out.println("select type: " +  product2.getItem());
        System.out.println("Movie ticket price: " + product2.getPrice());

        }
    }
