package sprint2.BlackBook.Chap08_Localize.question4;

/**
 * 
 * 1. nameが設定されているか確認
 * 2. Itemインスタンスを生成
 * 3. BuilderのnameをItemにコピー
 * 4. 完成したItemを返す
 * → BuilderからItemへ値を引き継いでいる。
 */
public class Item {
    private String name;

    public static class Builder {
        private String name;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Item build() {
            if (this.name == null) {
                throw new IllegalStateException();
            }
            Item item = new Item();
            item.name = this.name;
            return item;
        }

    }

    public String getName() {
        return name;
    }
}
