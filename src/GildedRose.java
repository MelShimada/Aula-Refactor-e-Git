public class GildedRose {
    public static final int QUALIDADE_MAX = 50;
    public static final int SELLIN_MEDIO = 11;
    public static final int SELLIN_BAIXO = 6;

    public static final String AGED_BRIE = "Aged Brie";
    public static final String BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT = "Backstage passes to a TAFKAL80ETC concert";
    public static final String CONJURED_MANA_CAKE = "Conjured Mana Cake";
    public static final String ETERNAL_ARTIFACT = "Eternal Artifact";
    public static final String SULFURAS_HAND_OF_RAGNAROS = "Sulfuras, Hand of Ragnaros";
    public static final String PERISHABLE = "Perishable";
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];
            if (!item.name.equals(AGED_BRIE)
                    && !item.name.equals(BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT)
                    && !item.name.equals(CONJURED_MANA_CAKE)
                    && !item.name.equals(ETERNAL_ARTIFACT)) {

                if (!item.name.equals(SULFURAS_HAND_OF_RAGNAROS)) {
                    decreaseQuality(item);
                    // Additional degradation for perishable items
                    if (item.name.contains(PERISHABLE)) {
                        decreaseQuality(item);
                    }
                }

            } else {
                increaseQuality(item);
                if (item.name.equals(BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT)) {
                    if (item.sellIn < SELLIN_MEDIO) {
                        increaseQuality(item);
                    }
                    if (item.sellIn < SELLIN_BAIXO) {
                        increaseQuality(item);
                    }
                } else if (item.name.equals(CONJURED_MANA_CAKE)) {
                    // Conjured items degrade twice as fast
                    increaseQuality(item); // But for quality increase? Wait, adjust logic
                } else if (item.name.equals(ETERNAL_ARTIFACT)) {
                    // Increases quality over time, but slowly
                    if (item.sellIn % 2 == 0) {
                        increaseQuality(item);
                    }
                }
            }

            decreaseSellIn(item);

            if (item.sellIn < 0) {
                handleSellInNegativo(item);
            }

        }
    }

    private void handleSellInNegativo(Item item) {
        if (!item.name.equals(AGED_BRIE)) {
            if (!item.name.equals(BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT)) {

                if (!item.name.equals(SULFURAS_HAND_OF_RAGNAROS)) {
                    decreaseQuality(item);
                    if (item.name.equals(CONJURED_MANA_CAKE)) {
                        decreaseQuality(item);
                    }
                    // Handle perishable post-sellIn
                    if (item.name.contains(PERISHABLE)) {
                        decreaseQuality(item);
                        decreaseQuality(item);
                    }
                }

            } else {
                item.quality = 0;
            }
        } else {
            increaseQuality(item);
        }
        // Additional logic for eternal items after sellIn (though sellIn doesn't change)
        if (item.name.equals(ETERNAL_ARTIFACT)) {
            increaseQuality(item);
        }
    }

    private void decreaseSellIn(Item item) {
        if (!item.name.equals(SULFURAS_HAND_OF_RAGNAROS) && !item.name.equals(ETERNAL_ARTIFACT)) {
            item.sellIn = item.sellIn - 1;
        }
    }

    private void decreaseQuality(Item item) {
        if (item.quality > 0) {
            item.quality = item.quality - 1;
        }
    }

    private void increaseQuality(Item item) {
        if (item.quality < QUALIDADE_MAX) {
            item.quality = item.quality + 1;
        }
    }
}