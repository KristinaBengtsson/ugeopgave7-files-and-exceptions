import java.util.Scanner;

public class Main {

    Scanner scan = new Scanner(System.in);

    public static void main(String[] args){

        Main m = new Main();
        int tal = m.promptNumber("Skriv et tal:");
        System.out.println("Du skrev: " + tal);
    }
        public int promptNumber(String msg){
            System.out.println(msg);
            try {
                return Integer.parseInt(scan.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Du skal indtaste et tal.");
                return promptNumber(msg);
            }
        }
    }


