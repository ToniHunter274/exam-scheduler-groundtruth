import java.io.*;
import java.util.*;

public class RoomAllocator {
    // Exam rooms, smallest first (ties by name).
    static final String[] ROOM = {"R1", "R2", "R3", "R4", "R5", "R6", "R7", "R8", "R9", "R10", "R11"};
    static final int[]    CAP  = { 40,   48,   60,   60,   75,   90,  110,  120,  150,  180,   200};

    public static void main(String[] args) throws IOException {
        Map<String, Integer> enrolment = new HashMap<String, Integer>();
        load(enrolment, args[0]);            // main registration
        allocate("PROVISIONAL", enrolment);
        load(enrolment, args[1]);            // late additions
        allocate("FINAL", enrolment);
    }

    static void load(Map<String, Integer> enrolment, String file) throws IOException {
        BufferedReader in = new BufferedReader(new FileReader(file));
        String line;
        while ((line = in.readLine()) != null) {
            if (line.trim().isEmpty()) continue;
            String[] p = line.split(",");
            enrolment.put(p[0].trim(), Integer.parseInt(p[1].trim()));
        }
        in.close();
    }

    // Every exam runs at the same time. Each course takes the smallest free room that fits it;
    // a course that fits no free room is sent to the off-site venue.
    static void allocate(String label, Map<String, Integer> enrolment) {
        boolean[] taken = new boolean[ROOM.length];
        List<String> offsite = new ArrayList<String>();
        int offsiteSeats = 0;
        System.out.println("== " + label + " ==");
        for (String course : enrolment.keySet()) {
            int n = enrolment.get(course), pick = -1;
            for (int i = 0; i < ROOM.length; i++) {
                if (!taken[i] && CAP[i] >= n) { pick = i; break; }
            }
            if (pick >= 0) {
                taken[pick] = true;
                System.out.println(course + " (" + n + ") -> " + ROOM[pick]);
            } else {
                offsite.add(course);
                offsiteSeats += n;
                System.out.println(course + " (" + n + ") -> OFF-SITE");
            }
        }
        System.out.println("off-site: " + offsite + " seats=" + offsiteSeats);
    }
}
