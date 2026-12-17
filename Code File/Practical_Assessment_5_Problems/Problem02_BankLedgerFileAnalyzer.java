import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Practical Problem 2: Exception-Safe Bank Ledger & Transaction File Analyzer
 * Modules Covered: 3, 4, 9 (Custom Exceptions, Chaining, Try-with-Resources, Collections, NIO.2 File I/O)
 */
public class Problem02_BankLedgerFileAnalyzer {

    // Custom checked exception
    public static class InsufficientFundsException extends Exception {
        public InsufficientFundsException(String message) {
            super(message);
        }
    }

    // Custom unchecked exception supporting cause chaining
    public static class CorruptTransactionException extends RuntimeException {
        public CorruptTransactionException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static void processTransactions(Path inputFile, Path auditFile, int topK) throws IOException {
        Map<String, Double> balances = new HashMap<>();
        List<String> rejectedLogs = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(inputFile, StandardCharsets.UTF_8)) {
            String line;
            int lineNo = 0;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (line.isBlank()) continue;
                try {
                    applyLine(line, balances);
                } catch (InsufficientFundsException e) {
                    rejectedLogs.add("Line " + lineNo + " [REJECTED]: " + e.getMessage());
                } catch (CorruptTransactionException e) {
                    rejectedLogs.add("Line " + lineNo + " [CORRUPT]: " + e.getMessage()
                            + " | Cause: " + e.getCause().getClass().getSimpleName());
                }
            }
        }

        // Top-K accounts by balance using min-heap PriorityQueue + Double.compare
        PriorityQueue<Map.Entry<String, Double>> minHeap = new PriorityQueue<>(
                Comparator.comparingDouble(Map.Entry::getValue)
        );
        for (Map.Entry<String, Double> entry : balances.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > topK) {
                minHeap.poll();
            }
        }

        List<Map.Entry<String, Double>> topAccounts = new ArrayList<>(minHeap);
        topAccounts.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        StringBuilder report = new StringBuilder("=== BANK LEDGER AUDIT REPORT ===\n");
        report.append("Top-").append(topK).append(" Accounts:\n");
        for (Map.Entry<String, Double> e : topAccounts) {
            report.append(String.format("  %-10s -> %.2f%n", e.getKey(), e.getValue()));
        }
        report.append("Rejected/Corrupt Entries (").append(rejectedLogs.size()).append("):\n");
        for (String r : rejectedLogs) {
            report.append("  ").append(r).append("\n");
        }

        Files.writeString(auditFile, report.toString(), StandardCharsets.UTF_8);
        System.out.println(report);

        assert Math.abs(balances.get("ACC101") - 5000.0) < 0.01;
        assert Math.abs(balances.get("ACC102") - 3200.0) < 0.01;
        assert rejectedLogs.size() == 2 : "Expected 2 rejected lines";
    }

    private static void applyLine(String line, Map<String, Double> balances) throws InsufficientFundsException {
        String[] parts = line.split(",");
        if (parts.length != 4) {
            throw new CorruptTransactionException("Malformed CSV columns: " + line,
                    new IllegalArgumentException("Expected 4 columns"));
        }
        String txnId = parts[0].trim();
        String acc = parts[1].trim();
        String type = parts[2].trim().toUpperCase();
        double amount;
        try {
            amount = Double.parseDouble(parts[3].trim());
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
        } catch (IllegalArgumentException e) {
            throw new CorruptTransactionException("Invalid amount in " + txnId, e);
        }

        double current = balances.getOrDefault(acc, 0.0);
        if ("DEPOSIT".equals(type)) {
            balances.put(acc, current + amount);
        } else if ("WITHDRAW".equals(type)) {
            if (amount > current) {
                throw new InsufficientFundsException(
                        txnId + " failed on " + acc + ": requested " + amount + ", balance " + current);
            }
            balances.put(acc, current - amount);
        } else {
            throw new CorruptTransactionException("Unknown txn type in " + txnId,
                    new IllegalArgumentException("Unknown type: " + type));
        }
    }

    public static void main(String[] args) throws IOException {
        Path tempDir = Files.createTempDirectory("bank_ledger_test_");
        Path inputFile = tempDir.resolve("transactions.csv");
        Path auditFile = tempDir.resolve("audit_report.txt");

        String sampleData = String.join("\n",
                "T1,ACC101,DEPOSIT,5000",
                "T2,ACC101,WITHDRAW,7000",
                "T3,ACC102,DEPOSIT,abc",
                "T4,ACC102,DEPOSIT,3200",
                "T5,ACC103,DEPOSIT,9100",
                "T6,ACC103,WITHDRAW,1100"
        );
        Files.writeString(inputFile, sampleData, StandardCharsets.UTF_8);

        processTransactions(inputFile, auditFile, 2);
        assert Files.exists(auditFile);
        System.out.println("ALL ASSERTIONS PASSED.");
    }
}

