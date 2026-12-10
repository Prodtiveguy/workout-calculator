import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class WorkoutLog {
    private List<WorkoutSession> sessions = new ArrayList<>();

    public void addSession(WorkoutSession session) {
        sessions.add(session);
    }

    public int getSize() {
        return sessions.size();
    }   

    public boolean isEmpty() {
        return sessions.isEmpty();
    }

    public WorkoutSession getSession(int number) {
        return sessions.get(number - 1);
    }

    public String getListText() {
        if (sessions.isEmpty()) {
            return "No workouts saved yet.";
        }
        String text = "";
        for (int i = 0; i < sessions.size(); i++) {
            text += (i + 1) + ". " + sessions.get(i).getDate() + "\n";
        }
        return text;
    }

    public void save(String fileName){
        List<String> lines = new ArrayList<>();
        for (WorkoutSession s : sessions){
            lines.add(s.getDate() + "," + s.getSeconds() + "," + s.getDistance());
        }
        try {
            Files.write(Path.of(fileName), lines);
        }catch (IOException e) {
            System.out.println("Couldn't save workouts: " + e.getMessage());
        }
    }

    public void load(String fileName){
        Path path = Path.of(fileName);
        if (!Files.exists(path)){
            return;
        }
        try {
            List<String> lines = Files.readAllLines(path);
            for (String line : lines){
                try{
                    String[] parts = line.split(",");
                    double seconds = Double.parseDouble(parts[1]);
                    int meters = Integer.parseInt(parts[2]);
                    sessions.add(new WorkoutSession(seconds , meters, parts[0]));
                }
                catch (ArrayIndexOutOfBoundsException | NumberFormatException e){
                    System.out.println("Couldn't load a workout: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Couldn't load workouts: " + e.getMessage());
        }
    }
    public void delete(int number){
        sessions.remove(number-1);
        save("workouts.txt");
    }

}