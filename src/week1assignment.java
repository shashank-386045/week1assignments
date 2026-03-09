import java.util.*;
import java.nio.file.*;
import java.io.*;

public class week1assignment {
    static Map<String, Set<String>> index = new HashMap<>();
    static Map<String, List<String>> docNgrams = new HashMap<>();
    static int N = 5;

    static List<String> extract(String text) {
        String[] words = text.toLowerCase().split("\\W+");
        List<String> grams = new ArrayList<>();
        for (int i = 0; i <= words.length - N; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < N; j++) sb.append(words[i + j]).append(" ");
            grams.add(sb.toString().trim());
        }
        return grams;
    }

    static void addDoc(String id, String text) {
        List<String> grams = extract(text);
        docNgrams.put(id, grams);
        for (String g : grams) {
            index.putIfAbsent(g, new HashSet<>());
            index.get(g).add(id);
        }
    }

    static void analyze(String id) {
        List<String> grams = docNgrams.get(id);
        Map<String, Integer> count = new HashMap<>();
        for (String g : grams) {
            Set<String> docs = index.getOrDefault(g, new HashSet<>());
            for (String d : docs) {
                if (!d.equals(id)) count.put(d, count.getOrDefault(d, 0) + 1);
            }
        }
        for (String d : count.keySet()) {
            int match = count.get(d);
            double sim = (match * 100.0) / grams.size();
            System.out.println(d + " " + sim + "%");
        }
    }

    public static void main(String[] args) throws Exception {
        addDoc("essay1", Files.readString(Path.of("essay1.txt")));
        addDoc("essay2", Files.readString(Path.of("essay2.txt")));
        analyze("essay1");
    }
}