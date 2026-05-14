

// AutoCloseable-ийг implement хийснээр try-with-resources ажиллах боломжтой болно
public class DungeonLog implements AutoCloseable {
    private boolean closed = false;
    private StringBuilder log = new StringBuilder();

    public void write(String entry) {
        log.append(entry).append("\n");
    }

    public boolean isClosed() {
        return closed;
    }

    @Override
    public void close() {
        // try блок дуусахад энэ method автоматаар дуудагдаж closed-ийг true болгоно
        this.closed = true;
    }
}