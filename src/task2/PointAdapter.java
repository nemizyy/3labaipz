package task2;

public class PointAdapter implements IPointDouble {
    private Point point;
    private static final double PPI = 96.0;  // pixels per inch
    private static final double CM_PER_INCH = 2.54;

    public PointAdapter(Point point) {
        this.point = point;
    }

    // Конвертація сантиметрів у пікселі
    private int cmToPixels(double cm) {
        return (int) Math.round(cm * PPI / CM_PER_INCH);
    }

    // Конвертація пікселів у сантиметри
    private double pixelsToCm(int pixels) {
        return pixels * CM_PER_INCH / PPI;
    }

    @Override
    public void setX(double x) {
        point.setX(cmToPixels(x));
    }

    @Override
    public void setY(double y) {
        point.setY(cmToPixels(y));
    }

    @Override
    public double getX() {
        return pixelsToCm(point.getX());
    }

    @Override
    public double getY() {
        return pixelsToCm(point.getY());
    }

    @Override
    public void draw() {
        point.draw();
    }
}
