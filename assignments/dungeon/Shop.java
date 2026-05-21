public class Shop {

    // ─────── 🟡 Stretch: finally block counter ───────
    public static int autoSaveCount =  0;

    public void buy(Character buyer, Item item) throws InsufficientGoldException {
        if (buyer.getGold() < item.getPrice()) {
            throw new InsufficientGoldException(
                buyer.getName() + "-ийн алт хүрэлцэхгүй байна"

            );
        }
        buyer.setGold(buyer.getGold() - item.getPrice());
    }

    // ─────── 🟡 Stretch (30 оноо) ───────

    public void autoSave(boolean shouldFail) {
        try {
            if (shouldFail) {
                throw new RuntimeException("Save failed");
            }
            
        } finally {
            autoSaveCount++;
        }
    }

    // ─────── 🔴 Bonus (10 оноо) ───────

    public void buyWithChain(Character buyer, Item item) throws Exception {
        try {
            buy(buyer, item);
        } catch (InsufficientGoldException cause) {
            throw new Exception("Transaction failed", cause);
        }
    }
}

