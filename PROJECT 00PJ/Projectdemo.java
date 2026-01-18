import java.util.Scanner;

class Train {
    String[] stations;
    int[] kms;
    int trainNo;
    String trainName;
    int s1 = 65, b1 = 40, b2 = 45, a1 = 30, a2 = 30, h1 = 15;

    public Train(String trainName, int trainNo, String[] stations, int[] kms) {
        this.trainName = trainName;
        this.trainNo = trainNo;
        this.stations = stations;
        this.kms = kms;
    }
}

    public class Projectdemo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Train[] t = new Train[2];  // Limited to initialized trains

        String[] station1 = {"Porbandar", "Rajkot", "Ahmedabad", "Baroda", "Bharuch", "Vapi", "Mumbai"};
        int[] kms1 = {0, 120, 240, 360, 480, 600, 720, 954};
        t[0] = new Train("Saurashtra Express", 19016, station1, kms1);

        String[] station2 = {"Jamnagar", "Rajkot", "Ahmedabad", "Surat", "Panvel", "Madgao", "Goa"};
        int[] kms2 = {0, 85, 332, 463, 563, 633, 692};  // Corrected length
        t[1] = new Train("Jamnagar Express", 190578, station2, kms2);

        System.out.println("Please Enter Start Point: ");
        String startpoint = sc.nextLine().trim().toLowerCase();  // Convert to lowercase for case-insensitive matching

        System.out.println("Please Enter End Point: ");
        String endpoint = sc.nextLine().trim().toLowerCase();

        boolean trainFound = false;

        for (int i = 0; i < t.length; i++) {
            int startIndex = -1;
            int endIndex = -1;

            for (int j = 0; j < t[i].stations.length; j++) {
                if (startIndex == -1 && t[i].stations[j].toLowerCase().equals(startpoint)) {
                    startIndex = j;
                }
                if (startIndex != -1 && t[i].stations[j].toLowerCase().equals(endpoint)) {
                    endIndex = j;
                    break;
                }
            }

            if (endIndex != -1) {
                trainFound = true;
                System.out.println("===== Train Found =====");
                System.out.println("Train Name: " + t[i].trainName);
                System.out.println("Train Number: " + t[i].trainNo);
                System.out.println("Route: " + startpoint + " -> " + endpoint);
                System.out.println("Distance: " + (t[i].kms[endIndex] - t[i].kms[startIndex]) + " km");
            }
        }

        if (!trainFound) {
            System.out.println("No train found between " + startpoint + " and " + endpoint);
        }

        sc.close();
    }
}