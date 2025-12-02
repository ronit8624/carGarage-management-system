import java.util.Scanner;

public class GarageBillingApp {
    public static void main(String[] args) {
        GarageService garageService = new GarageService();
        Scanner s = new Scanner(System.in);

        while(true){
            System.out.println("--Garage Service--");
            System.out.println("1. Add Customer");
            System.out.println("2. Display Services");
            System.out.println("3. Exit");
            System.out.println("4. Enter your choice");

            int choice = s.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.println("Enter Customer Name: ");
                    String name = s.next();
                    System.out.println("Enter Phone Number: ");
                    String phone = s.next();
                    System.out.println("Enter Car Number: ");
                    String carNumber = s.next();
                    System.out.println("Enter Car Model: ");
                    String model = s.next();
                    garageService.addCustomer(name,phone,carNumber,model);
                    break;
                case 2:
                    System.out.println("Enter Car Number");
                    String carNo = s.next();
                    garageService.createInvoice(carNo);
                    break;
                case 3:
                    System.out.println("Exiting.....  Thank You");
                    s.close();
                    return;
                default:
                    System.out.println("Invalid Choice. Try Again");
            }
        }
    }
}
