package Z1;

public enum Season {
    WINTER("Зима", -10),
    SPRING("Весна", 15),
    SUMMER("Лето", 25),
    AUTUMN("Осень", 10);

    private final String name;
    private final double averageTemperature;

    Season(String name, double averageTemperature) {
        this.name = name;
        this.averageTemperature = averageTemperature;
    }

    public String getName() {
        return name;
    }

    public double getAverageTemperature() {
        return averageTemperature;
    }

    public String getDescription() {
        if (this == SUMMER) {
            return "Теплое время года";
        } else {
            return "Холодное время года";
        }
    }

    public static void printPreference(Season season) {
        switch (season) {
            case SUMMER:
                System.out.println("Обожаю летооо");
                break;
            case WINTER:
                System.out.println("Я люблю зиму");
                break;
            case SPRING:
                System.out.println("Я люблю весну");
                break;
            case AUTUMN:
                System.out.println("Я люблю осень");
                break;
        }
    }
}
