// Problem 9.10: Byte Streams vs Character Streams
// Convert UTF-8 bytes into characters explicitly using InputStreamReader(ByteArrayInputStream, UTF_8).

import java.io.*;
import java.nio.charset.StandardCharsets;
public class StreamBridge {
    public static void main(String[] args) throws IOException {
        byte[] raw = "Java-UTF8".getBytes(StandardCharsets.UTF_8);
        try (var br = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(raw), StandardCharsets.UTF_8))) {
            System.out.println(br.readLine());
        }
    }
}
