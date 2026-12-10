import java.util.Scanner;

public class Main {

    private static double readMinutes(Scanner input) {
        while (true) {
            System.out.print("Duration in minutes:");
        try {
            double minutes = Double.parseDouble(input.nextLine().trim());
            WorkoutSession.checkSeconds(minutes * 60);
            return minutes;
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } 
        }
    }

    private static int readMeters(Scanner input){
        while (true) {
            System.out.print("Distance in meters:");
            try{
                double meters = Integer.parseInt(input.nextLine().trim());
                WorkoutSession.checkSeconds(meters);
                return (int) meters;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static String readDate(Scanner input){
        while (true) {
            System.out.print("Date (YYYY-MM-DD):");
            try{
                String date = input.nextLine().trim();
                WorkoutSession.checkDate(date);
                return date;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }catch (Exception e){
                System.out.println("Please enter a valid date.");
            }
        }
    }

    public static void main(String[] args) {
        WorkoutLog log = new WorkoutLog();
        log.load("workouts.txt");
        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.print("Command (list / add / quit): ");
            String command = input.nextLine().trim().toLowerCase();

            switch (command) {
                case "list" -> {
                    System.out.println(log.getListText());
                    if (!log.isEmpty()) {
                        System.out.print("Select a workout number: ");
                        String choice = input.nextLine().trim();
                        try {
                            int number = Integer.parseInt(choice);
                            if (number >= 1 && number <= log.getSize()) {
                                System.out.println(log.getSession(number));
                                System.out.println("Delete to remove workout.\n"+"Edit to change the workout.");
                                
                            } else {
                                System.out.println("No workout with that number.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a number.");
                        }
                    }

                }
                case "quit" -> running = false;
                default -> System.out.println("Unknown command.");
                case "add" -> {
                    double minutes = readMinutes(input);
                    int meters = readMeters(input);
                    String date = readDate(input);

                    log.addSession(new WorkoutSession(minutes * 60, meters, date));
                    log.save("workouts.txt");
                    System.out.println("Workout saved.");
                }
            }
        }

        input.close();
    }
}   