package util;

/**
 * Utility class - Provides helper methods for console display.
 * 
 * Demonstrates:
 * - Java 17 Text Blocks (multi-line strings with """)
 * - Static methods (called without creating an object)
 */
public class ConsoleHelper {

    // Text Block (Java 17) - multi-line string for the table header
    public static void printTableHeader() {
        String header = """
                +----------------------+--------------+--------------+-----------------+------------+--------+
                | Lesson Title         | Date Modified| Status       | Author          | Model      | ATA    |
                +----------------------+--------------+--------------+-----------------+------------+--------+""";
        System.out.println(header);
    }

    // Print table footer/separator
    public static void printTableFooter() {
        System.out.println("+----------------------+--------------+--------------+-----------------+------------+--------+");
    }

    // Text Block for the main menu
    public static void printMenu() {
        String menu = """
                
                ╔══════════════════════════════════════════╗
                ║      AIRPLANE LESSON MANAGER             ║
                ╠══════════════════════════════════════════╣
                ║  1. List All Lessons                     ║
                ║  2. Add New Lesson                       ║
                ║  3. Update Lesson                        ║
                ║  4. Delete Lesson                        ║
                ║  5. Search Lesson                        ║
                ║  6. Exit                                 ║
                ╚══════════════════════════════════════════╝
                """;
        System.out.println(menu);
    }

    // Text Block for search sub-menu
    public static void printSearchMenu() {
        String menu = """
                
                --- Search By ---
                1. Title
                2. Author
                3. Aircraft Model
                """;
        System.out.println(menu);
    }

    // Print a success message
    public static void printSuccess(String message) {
        System.out.println("\n✓ SUCCESS: " + message);
    }

    // Print an error message
    public static void printError(String message) {
        System.out.println("\n✗ ERROR: " + message);
    }
}
