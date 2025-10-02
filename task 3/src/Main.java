import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 3.g Opret mindst tre forskellige rum med lamper og vinduer
        Room room1 = new Room(2, 1);  // 2 lamper, 1 vindue
        Room room2 = new Room(3, 2);  // 3 lamper, 2 vinduer
        Room room3 = new Room(1, 1);  // 1 lampe, 1 vindue

        // 3.h Tilføj de tre rum til en samling
        ArrayList<Room> rooms = new ArrayList<>();
        rooms.add(room1);
        rooms.add(room2);
        rooms.add(room3);

        // 3.i Opret en ny bygning med rummene
        Building building = new Building(rooms, 2); // 2 etager

        // Test metoderne
        System.out.println("Samlet antal lamper i bygningen: " + countLampsInBuilding(building));
        System.out.println("Samlet antal vinduer i bygningen: " + countWindowsInBuilding(building));
        System.out.println("Samlet antal rum i bygningen: " + countRoomsInBuilding(building));
        System.out.println("Er bygningen normal: " + isNormal(building));

        // Test med en "unormal" bygning (flere etager end rum)
        ArrayList<Room> fewRooms = new ArrayList<>();
        fewRooms.add(room1);
        Building abnormalBuilding = new Building(fewRooms, 5); // 5 etager, kun 1 rum

        System.out.println("\nTest med unormal bygning:");
        System.out.println("Er bygningen normal: " + isNormal(abnormalBuilding));
    }

    // 3.j Tæl samlet antal lamper i bygningen
    public static int countLampsInBuilding(Building building) {
        int totalLamps = 0;
        // Gennemgå hvert rum og tilføj antal lamper
        for (Room room : building.getRooms()) {
            totalLamps += room.getNumberOfLamps();
        }
        return totalLamps;
    }

    // 3.j Tæl samlet antal vinduer i bygningen
    public static int countWindowsInBuilding(Building building) {
        int totalWindows = 0;
        // Gennemgå hvert rum og tilføj antal vinduer
        for (Room room : building.getRooms()) {
            totalWindows += room.getNumberOfWindows();
        }
        return totalWindows;
    }

    // 3.j Tæl samlet antal rum i bygningen
    public static int countRoomsInBuilding(Building building) {
        return building.getRooms().size();  // Returnerer størrelsen på rum-listen
    }

    // 3.k Tjek om bygningen er normal (floors <= rooms)
    public static boolean isNormal(Building building) {
        // En bygning er normal hvis antal etager er mindre end eller lig med antal rum
        return building.getNumberOfFloors() <= building.getRooms().size();
    }
}