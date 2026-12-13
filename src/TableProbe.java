import java.io.*;
import java.lang.reflect.Field;
import java.util.*;
// Evidence only: reports HashMap's internal table length after each put, plus JVM facts.
public class TableProbe {
    public static void main(String[] args) throws Exception {
        System.out.println("java.version=" + System.getProperty("java.version")
            + " jdk.map.althashing.threshold=" + System.getProperty("jdk.map.althashing.threshold"));
        Map<String, Integer> m = new HashMap<String, Integer>();
        Field f = HashMap.class.getDeclaredField("table");
        f.setAccessible(true);
        int n = 0;
        for (String file : args) {
            BufferedReader in = new BufferedReader(new FileReader(file));
            String line;
            while ((line = in.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String k = line.split(",")[0].trim();
                m.put(k, 0);
                Object[] t = (Object[]) f.get(m);
                System.out.println("put #" + (++n) + " " + k + " hashCode=" + k.hashCode() + " table=" + t.length);
            }
            in.close();
            System.out.println("order after " + file + ": " + m.keySet());
        }
    }
}
