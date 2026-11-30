public class Bilregister {
    private final java.util.ArrayList<Bil> bilar = new java.util.ArrayList<>();

    public void läggTill(Bil bil) {
        bilar.add(bil);
    }

    public java.util.ArrayList<Bil> hämtaAlla() {
        return new java.util.ArrayList<>(bilar);
    }

    public Bil sök_reg_nr(String reg_nr) {
        for (Bil bil : bilar) {
            if (bil.getReg_nr().equalsIgnoreCase(reg_nr)) {
                return bil;
            }
        }
        return null;
    }
}
