package edu.portfolio.week05.advancedswing;

import java.util.ArrayList;
import java.util.List;

/** Deterministic, in-memory teaching data; no host filesystem is enumerated. */
public final class ExplorerData {
    private ExplorerData() { }

    public record Entry(String name, boolean directory, String type, long bytes, String modified, String preview) { }
    public record Student(int id, String name, int age, String grade, double gpa) { }
    public record Contact(String name, String status, String detail) { }

    private static final List<Entry> FILES = List.of(
        new Entry("Documents", true, "Folder", 0, "2026-09-01", ""),
        new Entry("Pictures", true, "Folder", 0, "2026-09-02", ""),
        new Entry("Projects", true, "Folder", 0, "2026-09-03", ""),
        new Entry("Readme.txt", false, "TXT", 148, "2026-09-04", "Sample document\nThese contents are synthetic teaching data.\n"),
        new Entry("Schedule.csv", false, "CSV", 256, "2026-09-05", "week,topic\n5,Advanced Swing\n"),
        new Entry("Report.pdf", false, "PDF", 1024, "2026-09-06", "This synthetic entry is metadata only; no PDF is included."),
        new Entry("Vacation.jpg", false, "JPG", 4096, "2026-09-07", "Synthetic image-file entry; no image is opened."),
        new Entry("Main.java", false, "JAVA", 512, "2026-09-08", "// Synthetic example source file\nclass Main { }\n"),
        new Entry("Utils.java", false, "JAVA", 310, "2026-09-09", "// Synthetic helper entry\n")
    );

    public static List<Entry> children(String path) {
        return switch (normalize(path)) {
            case "/Home" -> FILES.subList(0, 5);
            case "/Home/Documents" -> FILES.subList(3, 6);
            case "/Home/Pictures" -> List.of(FILES.get(6));
            case "/Home/Projects" -> FILES.subList(7, 9);
            default -> List.of();
        };
    }

    public static List<Student> students() {
        return List.of(new Student(101,"Avery Chen",20,"A",3.85), new Student(102,"Morgan Patel",22,"B",3.20),
            new Student(103,"Jordan Kim",19,"A-",3.70), new Student(104,"Riley Okafor",21,"B+",3.40),
            new Student(105,"Casey Silva",23,"C",2.50), new Student(106,"Taylor Ali",20,"A",3.95));
    }

    public static List<Contact> contacts() {
        return List.of(new Contact("Alex Rivera","Online","Working on an assignment"),
            new Contact("Sam Lee","Away","Last seen recently"), new Contact("Jamie Noor","Offline","Available later"),
            new Contact("Robin Park","Online","In the library"));
    }

    public static String normalize(String path) {
        if (path == null || path.isBlank() || path.equals("/")) return "/Home";
        String p = path.replace('\\','/');
        while (p.length() > 1 && p.endsWith("/")) p = p.substring(0, p.length()-1);
        return p.startsWith("/") ? p : "/Home/" + p;
    }

    public static String parent(String path) {
        String p = normalize(path);
        int slash = p.lastIndexOf('/');
        return slash <= 0 ? p : p.substring(0, slash);
    }

    public static List<String> folderPaths() { return new ArrayList<>(List.of("/Home", "/Home/Documents", "/Home/Pictures", "/Home/Projects")); }
}
