import java.io.*; import java.util.*;
public class RoomAllocator {
  static final int[] CAP = {40, 48, 60, 60, 75, 90, 110, 120, 150, 180, 200}; // rooms R1..R11
  public static void main(String[] a) throws IOException {
    Map<String, Integer> enrol = new HashMap<String, Integer>();
    load(enrol, a[0]); allocate("PROVISIONAL", enrol);
    load(enrol, a[1]); allocate("FINAL", enrol);
  }
  static void load(Map<String, Integer> m, String f) throws IOException {
    BufferedReader in = new BufferedReader(new FileReader(f));
    for (String l; (l = in.readLine()) != null; ) { String[] p = l.split(","); m.put(p[0], Integer.parseInt(p[1])); }
    in.close();
  }
  static void allocate(String label, Map<String, Integer> m) { // all exams at once
    boolean[] taken = new boolean[CAP.length]; List<String> off = new ArrayList<String>(); int seats = 0;
    for (String c : m.keySet()) {
      int n = m.get(c), i = 0;
      while (i < CAP.length && (taken[i] || CAP[i] < n)) i++;
      if (i < CAP.length) taken[i] = true; else { off.add(c); seats += n; }
    }
    System.out.println(label + " off-site: " + off + " seats=" + seats);
  }
}
