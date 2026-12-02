package edu.portfolio.week05.advancedswing;

/** Dependency-free checks for navigation and deterministic synthetic sample data. */
public final class ExplorerDataTest {
    public static void main(String[] args) {
        check(ExplorerData.children("/Home").size() == 5, "Home item count");
        check(ExplorerData.children("/Home/Documents").size() == 3, "Documents contents");
        check(ExplorerData.children("/Home/Projects").get(0).name().equals("Main.java"), "Project sample ordering");
        check(ExplorerData.normalize("Home/Pictures/").equals("/Home/Home/Pictures"), "Relative path normalization");
        check(ExplorerData.normalize("/Home/Pictures/").equals("/Home/Pictures"), "Absolute path normalization");
        check(ExplorerData.parent("/Home/Projects").equals("/Home"), "Parent navigation");
        check(ExplorerData.parent("/Home").equals("/Home"), "Root navigation remains bounded");
        check(ExplorerData.students().size() == 6, "Synthetic student count");
        check(ExplorerData.students().stream().anyMatch(s -> s.gpa() < 3.0), "Renderer has below-threshold example");
        check(ExplorerData.contacts().stream().anyMatch(c -> c.status().equals("Away")), "Renderer has away example");
        System.out.println("ExplorerDataTest: all checks passed");
    }
    private static void check(boolean condition, String label) { if (!condition) throw new AssertionError(label); }
}
