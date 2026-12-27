package lab;

import java.util.*;

class MemoryStore_IStorage implements IStorage {
    final List<Reservation> rows = new ArrayList<>();

    @Override
    public void save(Reservation r) {
        rows.add(r);
    }

    @Override
    public int count() { return rows.size(); }
}
