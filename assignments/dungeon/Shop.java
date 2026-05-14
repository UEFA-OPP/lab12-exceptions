
public class Shop {
    public static int autoSaveCount = 0;

    public void buy(Character player, Item gear) throws InsufficientGoldException {
        // AI-ийн стандарт message-ийг өөрчлөв
        if (player.getGold() < gear.getPrice()) {
            String msg = "Гүйлгээ амжилтгүй: " + player.getName() + "-д " + gear.getPrice() + " алт хэрэгтэй.";
            throw new InsufficientGoldException(msg);
        }

        int updatedGold = player.getGold() - gear.getPrice();
        player.setGold(updatedGold);
    }

    public void autoSave(boolean failSwitch) {
        try {
            if (failSwitch) {
                throw new RuntimeException("Системийн алдаа: Хадгалж чадсангүй");
            }
        } finally {
            // Энэ хэсэг заавал ажиллах ёстой
            autoSaveCount++;
        }
    }

    public void buyWithChain(Character c, Item i) throws Exception {
        try {
            this.buy(c, i);
        } catch (InsufficientGoldException e) {
            // Error chaining хийж байна
            throw new Exception("Дэлгүүрийн системд алдаа гарлаа", e);
        }
    }
}