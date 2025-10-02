import java.util.ArrayList;

public class Building {
    private ArrayList<Room> rooms;  // Liste af rum i bygningen
    private int numberOfFloors;     // Antal etager i bygningen

    // Konstruktor, opretter bygning med rum og etager
    public Building(ArrayList<Room> rooms, int numberOfFloors) {
        this.rooms = rooms;
        this.numberOfFloors = numberOfFloors;
    }

    // Gætter metoder
    public ArrayList<Room> getRooms() {
        return rooms;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    // Sætter metoder
    public void setRooms(ArrayList<Room> rooms) {
        this.rooms = rooms;
    }

    public void setNumberOfFloors(int numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
    }
}