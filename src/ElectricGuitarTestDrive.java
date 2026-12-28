public class ElectricGuitarTestDrive {
    public static void main(String[] args) {
        ElectricGuitar g = new ElectricGuitar();
        g.setBrand("Fender");
        g.setNumOfPickups(3);
        g.setRockStarUsesIt(true);

        System.out.println("Brand: " + g.getBrand());
        System.out.println("Pickups: " + g.getNumOfPickups());
        System.out.println("RockStarUsesIt: " + g.getRockStarUsesIt());
    }
}
