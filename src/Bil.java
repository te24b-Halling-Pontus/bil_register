public class Bil {
    private final String registreringsnummer;
    private final String märke;
    private final int årsmodell;

    public Bil(String registreringsnummer, String märke, int årsmodell) {
        this.registreringsnummer = registreringsnummer;
        this.märke = märke;
        this.årsmodell = årsmodell;
    }

    public String getReg_nr() {
        return registreringsnummer;
    }

    public String getMärke() {
        return märke;
    }

    public int getÅrsmodell() {
        return årsmodell;
    }

    @Override
    public String toString() {
        return registreringsnummer + " - " + märke + ", " + årsmodell;
    }
}