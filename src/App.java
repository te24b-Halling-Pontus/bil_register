void main() {
    Bilregister bilregister = new Bilregister();
    bilregister.läggTill(new Bil("ABC123", "Volvo", 2007));
    bilregister.läggTill(new Bil("XYZ789", "Toyota", 2012));

    BilregisterVy vy = new BilregisterVy(bilregister);
    vy.kör();
}