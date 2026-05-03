// TODO: NotEnoughManaException класс бичнэ үү
// - RuntimeException классаас удамшина (unchecked exception)
// - Constructor: NotEnoughManaException(String message)
//   - super(message) дуудна
//
// public class NotEnoughManaException extends RuntimeException {
//     public NotEnoughManaException(String message) {
//         super(message);
//     }
// }

public class NotEnoughManaException extends RuntimeException {

    /**
     * Алдааны мэдээллийг эцэг класс (RuntimeException) руу дамжуулах конструктор.
     *
     * @param message Алдааны дэлгэрэнгүй тайлбар
     */
    public NotEnoughManaException(String message) {
        // super() ашиглан эцэг классын конструкторыг дуудна
        super(message);
    }
}
