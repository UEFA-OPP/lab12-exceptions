public class Item {

    // 1. Private талбарууд (Data Hiding)
    private String name;
    private int price;

    // 2. Constructor: Объектыг үүсгэх үед нэр болон үнийг оноож өгнө
    public Item(String name, int price) {
        this.name = name;
        this.price = price;
    }

    // 3. Getter: Барааны нэрийг буцаах
    public String getName() {
        return name;
    }

    // 4. Getter: Барааны үнийг буцаах
    public int getPrice() {
        return price;
    }
}
