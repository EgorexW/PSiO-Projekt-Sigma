package Crops;

public class Crops {
    private double x;
    private double y;
    private CropType type;

    public Crops(double x, double y, CropType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public CropType getType() {
        return type;
    }

    public void setType(CropType type) {
        this.type = type;
    }
}
