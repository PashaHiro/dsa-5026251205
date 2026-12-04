public class Cactus extends Plant {
    public Cactus(String name) {
        super(name);
    }

    public int dailyWaterMl() {
        return 30;
    }

    public String type() {
        return "Cactus";
    }
}