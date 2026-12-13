import java.io.*;
import java.util.*;

public class ExamScheduler {
    public static void main(String[] args) throws IOException {
        Map<Integer, Set<Integer>> conflicts = new HashMap<Integer, Set<Integer>>();
        BufferedReader courses = new BufferedReader(new FileReader(args[0]));
        String line;
        while ((line = courses.readLine()) != null) {
            if (line.trim().isEmpty()) continue;
            conflicts.put(Integer.parseInt(line.trim()), new HashSet<Integer>());
        }
        courses.close();
        BufferedReader pairs = new BufferedReader(new FileReader(args[1]));
        while ((line = pairs.readLine()) != null) {
            if (line.trim().isEmpty()) continue;
            String[] p = line.split(",");
            int a = Integer.parseInt(p[0].trim()), b = Integer.parseInt(p[1].trim());
            conflicts.get(a).add(b);
            conflicts.get(b).add(a);
        }
        pairs.close();

        Map<Integer, Integer> slot = new HashMap<Integer, Integer>();
        for (Integer course : conflicts.keySet()) {
            Set<Integer> taken = new HashSet<Integer>();
            for (Integer other : conflicts.get(course)) {
                if (slot.containsKey(other)) taken.add(slot.get(other));
            }
            int s = 1;
            while (taken.contains(s)) s++;
            slot.put(course, s);
        }

        int maxSlot = 0;
        for (int s : slot.values()) maxSlot = Math.max(maxSlot, s);
        System.out.println("java.version=" + System.getProperty("java.version"));
        System.out.println("visit order=" + conflicts.keySet());
        for (int s = 1; s <= maxSlot; s++) {
            List<Integer> in = new ArrayList<Integer>();
            for (Integer c : conflicts.keySet()) if (slot.get(c) == s) in.add(c);
            System.out.println("slot " + s + ": " + in);
        }
        System.out.println("slots used=" + maxSlot);
    }
}
