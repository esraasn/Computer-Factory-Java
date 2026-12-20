public class ComputerFactory {

    public static Computer createComputer(String request) throws Exception {
        String r = request.trim();

        if (r.equalsIgnoreCase("Lenovo Think")) return new Lenovo();
        else if (r.equalsIgnoreCase("ASUS")) return new ASUS();
        else throw new Exception("Your request is not approved");
    }
}