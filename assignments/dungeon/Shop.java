public class Shop {
    public static int autoSaveCount = 0;

    // Core: Checked exception шидэж байгаа тул 'throws' зарлах ёстой
    public void buy(Character buyer, Item item) throws InsufficientGoldException {
        if (buyer.getGold() < item.getPrice()) {
            throw new InsufficientGoldException(buyer.getName() + "-ийн алт хүрэлцэхгүй байна");
        }
        buyer.setGold(buyer.getGold() - item.getPrice());
    }

    // Stretch: finally блок нь алдаа гарсан ч, гараагүй ч ажиллана
    public void autoSave(boolean shouldFail) {
        try {
            if (shouldFail) {
                throw new RuntimeException("Save failed");
            }
        } finally {
            autoSaveCount++;
        }
    }

    // Bonus: Exception chaining - анхны алдааг (cause) дамжуулах
    public void buyWithChain(Character buyer, Item item) throws Exception {
        try {
            buy(buyer, item);
        } catch (InsufficientGoldException cause) {
            throw new Exception("Transaction failed", cause);
        }
    }
}