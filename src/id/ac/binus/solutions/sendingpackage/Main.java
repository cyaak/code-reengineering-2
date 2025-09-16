package id.ac.binus.solutions.sendingpackage;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int menu;

        do {
            System.out.println("\n1. Send Package");
            System.out.println("2. Exit");
            System.out.print("Choose: ");
            menu = scan.nextInt();
            scan.nextLine();

            if (menu == 1) {
                // Input Sender
                System.out.print("Sender Name: ");
                String senderName = scan.nextLine();
                System.out.print("Sender Phone: ");
                String senderPhone = scan.nextLine();
                System.out.print("Sender Address: ");
                String senderAddress = scan.nextLine();
                System.out.print("Sender City: ");
                String senderCity = scan.nextLine();
                System.out.print("Sender Country: ");
                String senderCountry = scan.nextLine();
                Person sender = new Person(senderName, senderPhone, senderAddress, senderCity, senderCountry);

                System.out.print("Receiver Name: ");
                String receiverName = scan.nextLine();
                System.out.print("Receiver Phone: ");
                String receiverPhone = scan.nextLine();
                System.out.print("Receiver Address: ");
                String receiverAddress = scan.nextLine();
                System.out.print("Receiver City: ");
                String receiverCity = scan.nextLine();
                System.out.print("Receiver Country: ");
                String receiverCountry = scan.nextLine();
                Person receiver = new Person(receiverName, receiverPhone, receiverAddress, receiverCity, receiverCountry);

                System.out.print("Package Type: ");
                String type = scan.nextLine();
                System.out.print("Weight (kg): ");
                double weight = scan.nextDouble();
                scan.nextLine();
                System.out.print("Description: ");
                String description = scan.nextLine();

                Package paket = new Package(type, weight, description);

                System.out.println("Sender:");
                printPerson(sender);
                System.out.println("\nReceiver:");
                printPerson(receiver);
                System.out.println("\nPackage:");
                printPackage(paket);
            }

        } while (menu != 2);

        scan.close();
    }

    private static void printPerson(Person person) {
        System.out.println("Name    : " + person.getName());
        System.out.println("Phone   : " + person.getPhone());
        System.out.println("Address : " + person.getAddress() + ", " + person.getCity() + ", " + person.getCountry());
    }

    private static void printPackage(Package paket) {
        System.out.println("Type        : " + paket.getType());
        System.out.println("Weight      : " + paket.getWeight() + " kg");
        System.out.println("Description : " + paket.getDescription());
    }
}
