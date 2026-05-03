public class Shop {

    public static int autoSaveCount = 0;

    // 1. Buy method - InsufficientGoldException заавал Exception-оос удамшсан байх ёстой
    public static void buy(Character buyer, Item item) throws InsufficientGoldException {
        // item.getPrice() функц Item класс дотор тодорхойлогдсон байх шаардлагатай
        if (buyer.getGold() < item.getPrice()) {
            throw new InsufficientGoldException("Not enough gold!");
        }
        buyer.setGold(buyer.getGold() - item.getPrice());
    }

    // 2. autoSave - Finally блок заавал ажиллана
    public static void autoSave(boolean shouldFail) {
        try {
            if (shouldFail) {
                throw new RuntimeException("Save failed");
            }
        } finally {
            // Алдаа гарсан ч, гараагүй ч энэ тоолуур нэмэгдэнэ
            autoSaveCount++;
        }
    }

    // 3. buyWithChain - Exception Chaining (Bonus)
    public static void buyWithChain(Character buyer, Item item) throws Exception {
        try {
            buy(buyer, item);
        } catch (InsufficientGoldException cause) {
            // Энд cause-г дамжуулснаар анхны алдааны мэдээллийг хадгалж үлдэнэ
            throw new Exception("Transaction failed", cause);
        }
    }
}