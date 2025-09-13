import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public class DailyJournal {
    public static void main(String[] args) {
        try {
            // Get today's date
            LocalDate today = LocalDate.now();
            String year = String.valueOf(today.getYear());
            String monthNumber = String.format("%02d", today.getMonthValue());
            String monthName = today.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
            String dateStr = today.toString(); // YYYY-MM-DD

            // Build the folder path
            Path folder = Paths.get(year, monthNumber + "-" + monthName);
            Files.createDirectories(folder);

            // Load template
            Path templatePath = Paths.get("template.md");
            String template = new String(Files.readAllBytes(templatePath));

            // Replace placeholder
            String entryContent = template.replace("YYYY-MM-DD", dateStr);

            // Save as new file
            Path entryFile = folder.resolve(dateStr + ".md");
            Files.write(entryFile, entryContent.getBytes());

            System.out.println("✅ Journal entry created: " + entryFile.toString());

        } catch (Exception e) {
            System.out.println("\u26A0 Error: " + e.getMessage());

        }
    }
}
