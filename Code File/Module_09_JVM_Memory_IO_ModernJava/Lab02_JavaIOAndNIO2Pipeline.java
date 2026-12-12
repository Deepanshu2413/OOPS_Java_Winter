import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.stream.Stream;

public class Lab02_JavaIOAndNIO2Pipeline {

    public static void main(String[] args) throws IOException {
        Path tempDir = Files.createTempDirectory("java_io_lab_");
        Path sourceLog = tempDir.resolve("app.log");
        Path binaryCopy = tempDir.resolve("app_copy.bin");

        try {
            System.out.println("=== 1. Writing Log via NIO.2 Files.writeString ===");
            String sampleLogs = """
                    2026-12-12 INFO  Server started on port 8080
                    2026-12-12 ERROR Database connection timeout
                    2026-12-12 INFO  Retrying connection pool
                    2026-12-12 ERROR Disk space low on /var/log
                    """;
            Files.writeString(sourceLog, sampleLogs, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

            System.out.println("=== 2. Copying via Buffered Byte Streams ===");
            try (var in = new BufferedInputStream(new FileInputStream(sourceLog.toFile()));
                 var out = new BufferedOutputStream(new FileOutputStream(binaryCopy.toFile()))) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }
            }
            System.out.println("Copied bytes: " + Files.size(binaryCopy));

            System.out.println("\n=== 3. Reading Character Stream with Explicit UTF-8 ===");
            int lineCount = 0;
            try (var reader = new BufferedReader(
                    new InputStreamReader(new FileInputStream(binaryCopy.toFile()), StandardCharsets.UTF_8))) {
                while (reader.readLine() != null) {
                    lineCount++;
                }
            }
            System.out.println("Total lines read via BufferedReader: " + lineCount);

            System.out.println("\n=== 4. NIO.2 Files.lines() Filter & Files.walk() ===");
            try (Stream<String> lines = Files.lines(sourceLog, StandardCharsets.UTF_8)) {
                List<String> errors = lines.filter(l -> l.contains("ERROR")).toList();
                errors.forEach(e -> System.out.println("  Matched: " + e));
            }

            System.out.println("Files inside temp directory:");
            try (Stream<Path> walk = Files.walk(tempDir)) {
                walk.filter(Files::isRegularFile).forEach(p -> System.out.println("  " + p.getFileName()));
            }
        } finally {
            Files.deleteIfExists(binaryCopy);
            Files.deleteIfExists(sourceLog);
            Files.deleteIfExists(tempDir);
            System.out.println("\nCleaned up temporary directory.");
        }
    }
}

