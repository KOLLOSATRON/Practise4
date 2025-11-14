package Z2;

public class main2 {
    public static void main(String[] args) {
        Clothes[] clothes = {
                new TShirt(Size.M, 25.0, "Синий"),
                new Pants(Size.L, 45.0, "Черный"),
                new Skirt(Size.S, 35.0, "Красный"),
                new Tie(Size.M, 20.0, "Зеленый"),
                new TShirt(Size.XS, 22.0, "Белый")
        };

        Atelier atelier = new Atelier();
        atelier.dressWomen(clothes);
        System.out.println();
        atelier.dressMan(clothes);
    }
}
