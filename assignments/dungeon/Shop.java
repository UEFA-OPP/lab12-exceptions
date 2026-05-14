

public class Shop {
    // 7-р даалгаврын counter
    public static int autoSaveCount = 0;

    // 4-р даалгавар: Үндсэн buy метод
    public void buy(Character buyer, Item item) throws InsufficientGoldException {
        if (buyer.getGold() < item.getPrice()) {
            throw new InsufficientGoldException(buyer.getName() + "-ийн алт хүрэхгүй байна");
        }
        buyer.setGold(buyer.getGold() - item.getPrice());
    }

    // 7-р даалгавар: Finally блок (Алдаа гарсан ч тоолуур нэмэгдэнэ)
    public void autoSave(boolean shouldFail) {
        try {
            if (shouldFail) {
                throw new RuntimeException("Save failed");
            }
        } finally {
            // try дотор юу ч болсон энэ хэсэг заавал ажиллана
            autoSaveCount++;
        }
    }

    // Bonus даалгавар: Exception Chaining
    public void buyWithChain(Character buyer, Item item) throws Exception {
        try {
            buy(buyer, item);
        } catch (InsufficientGoldException cause) {
            // Анхны алдааг (cause) дамжуулж шинэ Exception шиднэ
            throw new Exception("Transaction failed", cause);
        }
    }
}