public class Hund extends Djur implements Dresserad{

    public Hund(){
        super (5, 20000);
    }

    @Override
    public String läte(){
        return "voff voff";
    }

    public void spåra (String bytet){
        IO.println("Spårar " + bytet);
    }

    //Implementering av gränssnitt
    @Override
    public void sitt() {
        IO.println("sitt");
    }

    @Override
    public void apport() {
        IO.println("apport");
    }

    @Override
    public void kom() {
        IO.println("kom");
    }

}
