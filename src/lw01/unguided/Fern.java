public class Fern extends Plant {
    public Fern(String name) {
        super(name);
    }

    public int dailyWaterMl() {
        return 200;
    }

    public String type() {
        return "Fern";
    }
}