// ─────── 🟡 Stretch: try-with-resources ───────
//
// TODO: DungeonLog класс бичнэ үү
// - AutoCloseable interface-г implement хийнэ
// - private boolean closed = false;
// - private StringBuilder log = new StringBuilder();
// - write(String entry) → void: log.append(entry).append("\n")
// - isClosed() → boolean: closed утгыг буцаана
// - @Override close() → void: closed = true
//
// public class DungeonLog implements AutoCloseable {
//     ...
// }

public class DungeonLog implements AutoCloseable {

    private boolean closed = false;
    private StringBuilder log = new StringBuilder();

    /**
     * Лог руу шинэ мөр нэмэх функц
     */
    public void write(String entry) {
        if (!closed) {
            log.append(entry).append("\n");
        } else {
            System.out.println("Cannot write: Log is already closed.");
        }
    }

    /**
     * Лог хаагдсан эсэхийг шалгах
     */
    public boolean isClosed() {
        return closed;
    }

    /**
     * AutoCloseable интерфейсийн заавал дахин тодорхойлох (Override) ёстой функц.
     * try блок дуусахад энэ функц автоматаар ажиллана.
     */
    @Override
    public void close() {
        this.closed = true;
        System.out.println("DungeonLog has been closed automatically.");
    }

    // Тестэд хэрэг болж магадгүй гэж үзвэл лог харах функц нэмж болно
    @Override
    public String toString() {
        return log.toString();
    }
}
