public class BilregisterVy {
private final Bilregister bilregister;

    public BilregisterVy(Bilregister bilregister) {
        this.bilregister = bilregister;
    }

    public void kör() {
        boolean fortsätt = true;
        while (fortsätt) {
            visaMeny();

            switch (IO.readln()) {
                case "1" -> läggTillBil();
                case "2" -> visaBilar();
                case "3" -> IO.print(bilregister.sök_reg_nr(IO.readln("Registreringsnummer: ").trim()));
                case "0" -> fortsätt = false;
                default -> IO.println("Ogiltigt val.");
            }
        }
    }

    private void läggTillBil() {
        String nummer = IO.readln("Registreringsnummer: ");
        String märke = IO.readln("Märke: ");
        int år = Integer.parseInt(IO.readln("År (siffror): "));

        bilregister.läggTill(new Bil(nummer, märke, år));
        IO.println("Bilen har lagts till.");
    }

    private void visaBilar() {
        for (Bil bil : bilregister.hämtaAlla()) {
            IO.println(bil);
        }
        IO.readln();
    }

    private void visaMeny() {
        IO.println("1. Lägg till bil");
        IO.println("2. Visa bilar");
        IO.println("0. Avsluta");
        IO.print("Välj: ");
    }
}
