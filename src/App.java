public class App {
    public static void main(String[] args) {

        Hund h = new Hund();
        h.sitt();
        h.apport();
        h.kom();

        IO.println("-----");

        Djur[] djurfalt = new Djur[5];

        djurfalt[0] = new Hund();
        djurfalt[1] = new Hund();
        djurfalt[2] = new Katt();
        djurfalt[3] = new Katt();
        djurfalt[4] = new Mus();

        for (Djur d : djurfalt) {
            IO.println(d.läte());
        }
        
    }
}
