public class Drink {
    double price; //variabel til at gemme prisen

    public void setPrice(double price){ //metoden til at gemme prisen
        if(price < 0){ //Hvis prisen er mindre ens 0
        throw new IllegalArgumentException("Prisen kan ikke være mindre en 0"); //Kast
        }
        this.price = price;
    }
}
