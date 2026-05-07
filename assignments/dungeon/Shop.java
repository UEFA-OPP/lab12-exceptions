public class Shop {
    // 6-р даалгаварт ашиглах статик тоолуур
    public static int autoSaveCount = 0;

    // 4-р даалгавар: Үндсэн худалдан авалт
    public void buy(Character buyer, Item item) throws InsufficientGoldException {
        if (buyer.getGold() < item.getPrice()) {
            throw new InsufficientGoldException(
                    buyer.getName() + "-ийн алт хүрэлцэхгүй байна"
            );
        }
        buyer.setGold(buyer.getGold() - item.getPrice());
    }

    // 6-р даалгавар (Stretch): Finally блокын хэрэглээ
    public void autoSave(boolean shouldFail) {
        try {
            if (shouldFail) {
                throw new RuntimeException("Save failed");
            }
        } finally {
            // Алдаа гарсан ч, гараагүй ч заавал ажиллана
            autoSaveCount++;
        }
    }

    // 7-р даалгавар (Bonus): Exception chaining
    public void buyWithChain(Character buyer, Item item) throws Exception {
        try {
            buy(buyer, item);
        } catch (InsufficientGoldException cause) {
            // Өмнөх алдааг (cause) шинэ Exception дотор боож шидэх
            throw new Exception("Transaction failed", cause);
        }
    }
}