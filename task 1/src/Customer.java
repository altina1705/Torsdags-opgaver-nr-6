package file;
//1.a + d ved at gøre kundens detaljer private
public class Main {
  public static void main(String[] args) {
      private String firstName;
      private String lastName;
      private String username;
      private int id;
      static int counter = 0;

      //1.b
    public Customer(String firstName, String lastName, String username) {
          this.firstName = firstName;
          this.lastName = lastName;
          this.username = username;

          //1.c
          counter++;
          this.id = counter;
      }
      public String getFirstName () {
          return firstName;
          public String getLastName () {
              return lastName;
          }
          public String getUsername () {
              return username;
          }
          public int getId () {
              return id;

              public static int getCounter () {
                  return counter;
              }
          }
          //1.d

          public String toString () {
              return "Customer{" +
                      "id=" + idc +
                      ", firstName='" + firstName + '/' ' +
              ", username='" + username + '/' ' +
              '}';
          }
      }

  }