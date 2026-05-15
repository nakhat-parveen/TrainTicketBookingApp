package ticketbooking.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticketbooking.entities.Ticket;
import ticketbooking.entities.Train;
import ticketbooking.entities.User;
import ticketbooking.util.UserServiceUtil;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class UserBookingService {
  private User user;

  List<User> userList;

  private ObjectMapper objectMapper=  new ObjectMapper();

  private static final String USERS_PATH= "src/main/java/ticketbooking/localdb/users.json";

  public UserBookingService(User user) throws IOException {
      this.user= user;
      loadUsers();
  }

    public UserBookingService() throws  IOException{
     loadUsers();
    }

    public List<User> loadUsers() throws IOException{
        File users = new File(USERS_PATH);
        userList = objectMapper.readValue(users, new TypeReference<List<User>>() {
        });
        return userList;
    }

  public boolean loginUser(){
      Optional<User> founduser = userList.stream().filter( user1 -> { return
                              user1.getName().equalsIgnoreCase(user.getName())
                              && UserServiceUtil.checkPassword(user.getPassword(), user1.getHashPassword());
                              }).findFirst();
      return founduser.isPresent();
  }

  public boolean signUp(User user1){
      try {
          userList.add(user1);
          saveUserListToFile();
          return Boolean.TRUE;
      } catch (IOException e){
          return Boolean.FALSE;
      }
  }

    private void saveUserListToFile() throws IOException {
      File usersFile = new File(USERS_PATH);
      objectMapper.writeValue(usersFile, userList);
    }

    public void fetchbooking(){
        Optional<User> userFetched = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(), user1.getHashPassword());
        }).findFirst();
        if(userFetched.isPresent()){
            userFetched.get().printTickets();
        }
    }

    public Boolean cancelBooking(String ticketId) throws IOException{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the ticket id to cancel");
        ticketId = sc.next();
        if (ticketId == null || ticketId.isEmpty()) {
            System.out.println("Ticket ID cannot be null or empty.");
            return Boolean.FALSE;
        }
        String tid = ticketId;
        boolean removed = user.getTicketsBooked().removeIf(ticket -> ticket.getTicketId().equals(tid));
        if (removed) {
            System.out.println("Ticket with ID " + ticketId + " has been canceled.");
            return Boolean.TRUE;
        }else{
            System.out.println("No ticket found with ID " + ticketId);
            return Boolean.FALSE;
        }
    }

    public List<Train> getTrains(String source, String destination) {
      try {
          TrainService trainService =  new TrainService();
          return trainService.getTrains(source, destination);
      } catch (IOException e) {
          System.out.println("Could not fetch Trains");
          return new ArrayList<>();
      }

    }

    public List<List<Integer>> fetchSeats(Train trainSelectedForBooking) {
        return trainSelectedForBooking.getSeats();
    }

    public Boolean bookTrainSeat(Train trainSelectedForBooking, int row, int seat) throws IOException {
      TrainService trainService = new TrainService();
       List<List<Integer>> seats =  trainSelectedForBooking.getSeats();
       if(row >=0 && row < seats.size() && seat >=0 && seat < seats.get(row).size()){
           if(seats.get(row).get(seat) == 0){
               seats.get(row).set(seat, 1);
               trainSelectedForBooking.setSeats(seats);
               trainService.addTrains(trainSelectedForBooking);
               return true;
           }else {
               return false; // Seat is already booked
           }
       }else {
           return false; // Invalid row or seat index
       }
    }
}
