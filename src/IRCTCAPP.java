import java.util.Scanner;
import java.util.List;

public class IRCTCAPP {

    private final Scanner sc = new Scanner(System.in);
    private final UserService userService = new UserService();
    private final BookingService bookingService = new BookingService();

    static void main(String[] args) {
        new IRCTCAPP().start();
    }

    public void start()
    {
        while(true)
        {
            System.out.println("Welcom to IRCTC APP..");
            if(!userService.isLoggedIn())
            {
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exist");
                System.out.println("Enter Choice..");
                int choice = sc.nextInt();

                switch (choice)
                {
                    case 1 -> register();
                    case 2 -> login();
                    case 3 -> exitApp();
                    default -> System.out.println("Invalid Choice..");
                }
            } else {
                    showUserMenu();
            }
        }
    }

    public void register()
    {
        System.out.println("Enter Information : ");
        System.out.println("1. Enter Username : ");
        String username = sc.next();
        System.out.println("2. Enter Password..");
        String password = sc.next();
        System.out.println("3. Enter Full Name..");
        String fullName = sc.next();
        System.out.println("4. Enter Contact : ");
        String contact = sc.next();

        userService.registerUser(username,password,fullName,contact);
    }

    public void login()
    {
        System.out.println(("Enter Credentials.."));
        System.out.println("1. Enter username : ");
        String username = sc.next();
        System.out.println("2. Enter password: ");
        String password = sc.next();

        userService.loginUser(username,password);
    }

    private void showUserMenu()
    {
        while(userService.isLoggedIn())
        {
            System.out.println("\n ----User Menu-----");
            System.out.println("1. Search Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. View My Tickets");
            System.out.println("4. Cancel Tickets");
            System.out.println("5. View All Trains");
            System.out.println("6. Logout: ");
            System.out.println("Enter Choice : ");

            int choice = sc.nextInt();
            switch (choice)
            {
                case 1 -> searchTrain();
                case 2 -> bookTicket();
                case 3 -> viewMyTicket();
                case 4 -> cancelTicket();
                case 5 -> bookingService.listAllTrains();
                case 6 -> userService.logOutUser();
                default -> System.out.println("Invalid Choice..");
            }
        }
    }

    private void searchTrain()
    {
        System.out.println("Enter source station: ");
        String source  = sc.next();
        System.out.println("Enter Destination station : ");
        String dest = sc.next();

        List<Train> trains = bookingService.searchTrain(source,dest);
        if(trains.isEmpty())
        {
            System.out.println("No Trains found between " + source + " and "+ dest);
            return;
        }
        System.out.println("Trains found..");
        for(Train t : trains)
        {
            System.out.println(t);
        }

        System.out.println("Do you want to book ticket ? (yes/no)");
        String choice = sc.next();
        if(choice.equalsIgnoreCase("yes"))
        {
            System.out.println("Enter Train Id to book : ");
            int trainId = sc.nextInt();
            System.out.println("Enter number of seats to book: ");
            int seatCnt = sc.nextInt();

            Ticket ticket = bookingService.bookTicket(userService.getCurrUser(),trainId,seatCnt);
            if(ticket != null)
            {
                System.out.println("Booking successfull..");
                System.out.println(ticket);
            }
        } else {
            System.out.println("Returning to user menu..");
        }
    }


    public void bookTicket()
    {
        System.out.println("Enter soucre Station");
        String source = sc.next();
        System.out.println("Enter dest station.");
        String dest = sc.next();


        List<Train> trains = bookingService.searchTrain(source,dest);
        if(trains.isEmpty())
        {
            System.out.println("No Trains available for booking");
            return;
        }
        System.out.println("Available trains..");
        for(Train t : trains)
        {
            System.out.println(t);
        }

        System.out.println("Enter TrainId to book: ");
        int trainId = sc.nextInt();
        System.out.println("Enter no. of seats to book: ");
        int seatCnt = sc.nextInt();

        Ticket ticket = bookingService.bookTicket(userService.getCurrUser(),trainId,seatCnt);

        if(ticket != null)
        {
            System.out.println("Booking Successfull..");
            System.out.println(ticket);
        }
    }


    private void viewMyTicket()
    {
        List<Ticket> tickets = bookingService.getTicketByUser(userService.getCurrUser());
        if(tickets.isEmpty())
        {
            System.out.println("No Ticket booked yet");
        } else {
            System.out.println("Your Tickets..");
            for(Ticket t : tickets)
            {
                System.out.println(t);
            }
        }
    }

    private void cancelTicket()
    {
        System.out.println("Enter Ticket Id: ");
        int ticketId = sc.nextInt();

        bookingService.cancelTicket(ticketId,userService.getCurrUser());
    }

    public void exitApp()
    {
        System.out.println("Thank You for using IRTCT App");
        System.exit(0);
    }
}
