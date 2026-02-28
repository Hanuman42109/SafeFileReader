import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SafeFileReader {

    private static final Logger LOGGER = Logger.getLogger(SafeFileReader.class.getName());

    /**
     * Reads the contents of a file and returns them as a String.
     * Returns an empty Optional if the file cannot be read for any reason.
     * No exception or internal detail is propagated to the caller.
     */
    public static Optional<String> readFile(String filePath) {

        // 1. Validate input before doing anything
        if (filePath == null || filePath.isBlank()) {
            LOGGER.warning("readFile called with null or blank path.");
            return Optional.empty();   // Fail safely: return empty, not an exception
        }

        StringBuilder content = new StringBuilder();

        // 2. try-with-resources guarantees the reader is closed even if an
        //    exception is thrown, so there is no resource leak.
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append(System.lineSeparator());
            }
            return Optional.of(content.toString());

        } catch (IOException e) {
            // 3. Log the full technical detail internally (for developers/ops)
            LOGGER.log(Level.SEVERE, "Failed to read file: " + filePath, e);

            // 4. Return empty to the caller. Do NOT expose the stack trace or
            //    internal path information to the outside world.
            return Optional.empty();
        }
    }

    public static void main(String[] args) {
        String path = "data/config.txt";

        Optional<String> result = readFile(path);

        // 5. The caller checks presence before use, so there is no NullPointerException risk
        if (result.isPresent()) {
            System.out.println("File contents:\n" + result.get());
        } else {
            // User-facing message is generic, so no sensitive detail is leaked
            System.out.println("The file could not be loaded. Please check the path and try again.");
        }
    }
}