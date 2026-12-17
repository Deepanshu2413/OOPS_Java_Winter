// Module 7 — Class Lab Q2: Coding - Design a Storage Management System
// CodeChef URL: https://www.codechef.com/practice/course/lld/LLDCLEANCD2/problems/CNCDTWO11
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Storage storage = new MemoryStorage();
        StorageService storageService = new StorageService(storage);

        storageService.saveData("Report A");
        storageService.saveData("Monthly Summary");
        System.out.println(storageService.loadData());

        storageService.clearStorage();
        System.out.println(storageService.loadData());
    }
}

interface Storage {
    void save(String data);
    List<String> load();
    void clear();
}

class MemoryStorage implements Storage {
    private List<String> dataStore = new ArrayList<>();

    @Override
    public void save(String data) {
        if (data == null || data.trim().isEmpty()) return;
        dataStore.add(data);
    }

    @Override
    public List<String> load() { return dataStore; }

    @Override
    public void clear() { dataStore.clear(); }
}

class BackupStorage implements Storage {
    private List<String> backupStore = new ArrayList<>();

    @Override
    public void save(String data) {
        if (data == null || data.trim().isEmpty()) return;
        backupStore.add(data);
    }

    @Override
    public List<String> load() { return backupStore; }

    @Override
    public void clear() { backupStore.clear(); }
}

class StorageService {
    private Storage storage;

    public StorageService(Storage storage) {
        this.storage = storage;
    }

    public void saveData(String data) { storage.save(data); }
    public List<String> loadData() { return storage.load(); }
    public void clearStorage() { storage.clear(); }
}
