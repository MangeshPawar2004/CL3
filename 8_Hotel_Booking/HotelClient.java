import java.rmi.Naming;
import java.util.Scanner;

public class HotelClient {

    public static void main(String[] args) {

        try {

            HotelService service =
                    (HotelService) Naming.lookup("rmi://localhost/HotelService");

            Scanner sc = new Scanner(System.in);

            while (true) {

                System.out.println("\n1. Book Room");
                System.out.println("2. Cancel Booking");
                System.out.println("3. Exit");

                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                sc.nextLine();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Guest Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Room Number: ");
                        int room = sc.nextInt();

                        boolean booked =
                                service.bookRoom(name, room);

                        if (booked)
                            System.out.println("Room Booked");
                        else
                            System.out.println("Room Already Booked");

                        break;

                    case 2:

                        System.out.print("Enter Guest Name: ");
                        String cancelName = sc.nextLine();

                        boolean cancel =
                                service.cancelBooking(cancelName);

                        if (cancel)
                            System.out.println("Booking Cancelled");
                        else
                            System.out.println("Guest Not Found");

                        break;

                    case 3:

                        System.exit(0);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}