import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {
    private List<Train> trainList = new ArrayList<>();
    private List<Ticket> ticketList = new ArrayList<>();

    public BookingService() {
        trainList.add(new Train(101,"Rajdhani Express","Agra","Delhi",100));
        trainList.add(new Train(102,"Vande Bharat Express","Agra","Goa",10));
        trainList.add(new Train(104,"Tejas Express","Mathura","Delhi",70));
        trainList.add(new Train(103,"Gatiman Express","Aligarh","Bengaluru",90));
        trainList.add(new Train(105,"Aandhi Express","Hathras","Noida",106));
    }

    public List<Train> searchTrain(String source, String destination)
    {
        List<Train> res = new ArrayList<>();
        for(Train t : trainList)
        {
            if(t.getSource().equalsIgnoreCase(source) && t.getDestination().equalsIgnoreCase(destination))
            {
                res.add(t);
            }
        }
        return res;
    }

    public  Ticket bookTicket(User user, int trainId, int seatCnt)
    {
        for(Train t : trainList) {
            if(t.getId() == trainId)
            {
                if(t.bookSeats(seatCnt))
                {
                    Ticket ticket = new Ticket(user,t,seatCnt);
                    ticketList.add(ticket);
                    return ticket;
                }
                else
                {
                    System.out.println("No Enought seats Available..");
                    return null;
                }
            }
        }
        System.out.println("TrainId Not found..");
        return null;
    }

    public List<Ticket> getTicketByUser(User user)
    {
        List<Ticket> res = new ArrayList<>();
        for(Ticket t : ticketList)
        {
            if(t.getUser().getUsername().equalsIgnoreCase(user.getUsername()))
            {
                res.add(t);
            }
        }
        return res;
    }

    public boolean cancelTicket(int TicketId, User user)
    {
        Iterator<Ticket> it = ticketList.iterator();
        while(it.hasNext())
        {
            Ticket t = it.next();
            if(t.getTicketId() == TicketId &&
                t.getUser().getUsername().equalsIgnoreCase(user.getUsername()))
            {
                Train tr = t.getTrain();
                tr.cancelSeats(t.getSeatBooked());
                it.remove();
                System.out.println("Ticket : "+TicketId +" Cancelled successfully..");
                return true;
            }

        }

        System.out.println("Ticket not found or does not belong to current user..");
        return false;
    }

    public void listAllTrains()
    {
        for(Train t : trainList)
        {
            System.out.println(t);
        }
    }
}
