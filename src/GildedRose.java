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
            updateDailyQuality(item);

            decreaseSellIn(item);

            if (item.sellIn < 0) {
                handleSellInNegativo(item);
            }

        }
    }

    private void updateDailyQuality(Item item) {
        switch (item.name) {
            case AGED_BRIE:
                increaseQuality(item);
                break;
            case BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT:
                increaseQuality(item);
                if (item.sellIn < SELLIN_MEDIO) {
                    increaseQuality(item);
                }
                if (item.sellIn < SELLIN_BAIXO) {
                    increaseQuality(item);
                }
                break;
            case CONJURED_MANA_CAKE:
                decreaseQuality(item);
                decreaseQuality(item);
                break;
            case ETERNAL_ARTIFACT:
                increaseQuality(item);
                // Increases quality over time, but slowly
                if (item.sellIn % 2 == 0) {
                    increaseQuality(item);
                }
                break;
            case SULFURAS_HAND_OF_RAGNAROS:
                break;
            default:
                decreaseQuality(item);
                if (item.name.contains(PERISHABLE)) {
                    decreaseQuality(item);
                }
                break;
        }
    }

    private void handleSellInNegativo(Item item) {

        switch (item.name) {
            case AGED_BRIE:
                increaseQuality(item);
                break;
            case BACKSTAGE_PASSES_TO_A_TAFKAL_80_ETC_CONCERT:
                item.quality = 0;
                break;
            case SULFURAS_HAND_OF_RAGNAROS:
                break;
            default:
                decreaseQuality(item);
                if (item.name.equals(CONJURED_MANA_CAKE)) {
                    decreaseQuality(item);
                }
                if (item.name.contains(PERISHABLE)) {
                    decreaseQuality(item);
                    decreaseQuality(item);
                }
                break;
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