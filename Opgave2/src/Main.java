import java.util.Scanner;

public class Main {
    Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        Drink drink = new Drink();

    /* === Okay stop lige.... jeg forvirre migselv, start igen under
      //  double price = drink.setPrice("Sæt prisen:");
        //System.out.println("Du skrev: " + price);}
   // public double setPrice(String msg){
     //   System.out.println(msg);
        //  drink.setPrice(15.0);
    //    System.out.println("Prisen er sat til: " + drink.price);
      //  double price = price???
        //System.out.println("Indtast den ønskede pris");
*/
        //Positiv pris
        try {
            drink.setPrice();
            System.out.println("Prisen er nu: " + drink.price);
        } catch (IllegalArgumentException e) {
            System.out.println("Prisen er ugyldig " + e.getMessage());
        }
    }
}
