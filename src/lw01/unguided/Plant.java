public abstract class Plant implements WaterNeeds {
    private String name;

    public Plant(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract int dailyWaterMl();

    public abstract String type();

    public int waterForDays() {
        return waterForDays(7);
    }

    public int waterForDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be positive");
        }
        return dailyWaterMl() * days;
    }

    public String summary() {
        return name + " | " + type() + " | " + waterForDays() + " ml/week";
    }
}