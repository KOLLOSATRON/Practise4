package Z1;

public class main1 {
    public static void main(String[] args) {
        Season favoriteSeason = Season.SUMMER;
        System.out.println("Мое любимое время года: " + favoriteSeason.getName());
        System.out.println("Средняя температура: " + favoriteSeason.getAverageTemperature() + "°C");
        System.out.println("Описание: " + favoriteSeason.getDescription());
        System.out.println();
        System.out.print("Мое отношение: ");
        Season.printPreference(favoriteSeason);
        System.out.println();
        System.out.println("Все времена года:");
        for (Season season : Season.values()) {
            System.out.println("Время года: " + season.getName() +
                    ", Средняя температура: " + season.getAverageTemperature() + "°C" +
                    ", Описание: " + season.getDescription());
        }
    }
}
