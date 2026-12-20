import java.util.Scanner;

public class ComputerProduction {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("Enter your request");
            String request = input.nextLine();

            Computer computer = ComputerFactory.createComputer(request);
            System.out.println("The type of computer is: " + computer.getType());
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }

        input.close();
        System.out.println("The production of computer is finished.");
    }
}