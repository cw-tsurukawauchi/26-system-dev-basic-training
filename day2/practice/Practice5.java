public class Practice5 {
  public static void main(String[] args) {
    Movie movie = new Movie("Harry Potter", 20);

    movie.reserveSeats(5); 
    System.out.println(" ");
    
    movie.cancelSeats(2);
    System.out.println(" ");

    movie.reserveSeats(20);
    System.out.println(" ");
    
    movie.cancelSeats(3);
    System.out.println(" ");

    movie.cancelSeats(1);
  }
}
