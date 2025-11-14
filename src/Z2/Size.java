package Z2;

public enum Size {
    XXS(32, "Детский размер"),
    XS(34, "Взрослый размер"),
    S(36, "Взрослый размер"),
    M(38, "Взрослый размер"),
    L(40, "Взрослый размер");

    private final int euroSize;
    private final String description;

    Size(int euroSize, String description) {
        this.euroSize = euroSize;
        this.description = description;
    }

    public int getEuroSize() {
        return euroSize;
    }

    public String getDescription() {
        return description;
    }
}

interface MenClothing {
    void dressMan();
}

interface WomenClothing {
    void dressWomen();
}

abstract class Clothes {
    protected Size size;
    protected double cost;
    protected String color;

    public Clothes(Size size, double cost, String color) {
        this.size = size;
        this.cost = cost;
        this.color = color;
    }

    public Size getSize() { return size; }
    public double getCost() { return cost; }
    public String getColor() { return color; }
}

class TShirt extends Clothes implements MenClothing, WomenClothing {
    public TShirt(Size size, double cost, String color) {
        super(size, cost, color);
    }

    @Override
    public void dressMan() {
        System.out.println("Мужская футболка: размер " + size + " (" + size.getEuroSize() +
                "), цвет " + color + ", цена " + cost);
    }

    @Override
    public void dressWomen() {
        System.out.println("Женская футболка: размер " + size + " (" + size.getEuroSize() +
                "), цвет " + color + ", цена " + cost);
    }
}

class Pants extends Clothes implements MenClothing, WomenClothing {
    public Pants(Size size, double cost, String color) {
        super(size, cost, color);
    }

    @Override
    public void dressMan() {
        System.out.println("Мужские штаны: размер " + size + " (" + size.getEuroSize() +
                "), цвет " + color + ", цена " + cost);
    }

    @Override
    public void dressWomen() {
        System.out.println("Женские штаны: размер " + size + " (" + size.getEuroSize() +
                "), цвет " + color + ", цена " + cost);
    }
}

class Skirt extends Clothes implements WomenClothing {
    public Skirt(Size size, double cost, String color) {
        super(size, cost, color);
    }

    @Override
    public void dressWomen() {
        System.out.println("Юбка: размер " + size + " (" + size.getEuroSize() +
                "), цвет " + color + ", цена " + cost);
    }
}

class Tie extends Clothes implements MenClothing {
    public Tie(Size size, double cost, String color) {
        super(size, cost, color);
    }

    @Override
    public void dressMan() {
        System.out.println("Галстук: размер " + size + " (" + size.getEuroSize() +
                "), цвет " + color + ", цена " + cost);
    }
}

class Atelier {
    public void dressWomen(Clothes[] clothes) {
        System.out.println("=== ЖЕНСКАЯ ОДЕЖДА ===");
        for (Clothes item : clothes) {
            if (item instanceof WomenClothing) {
                ((WomenClothing) item).dressWomen();
            }
        }
    }

    public void dressMan(Clothes[] clothes) {
        System.out.println("=== МУЖСКАЯ ОДЕЖДА ===");
        for (Clothes item : clothes) {
            if (item instanceof MenClothing) {
                ((MenClothing) item).dressMan();
            }
        }
    }
}


