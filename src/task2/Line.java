package task2;

public class Line {
    private IPointDouble start;
    private IPointDouble end;

    public Line(IPointDouble start, IPointDouble end) {
        this.start = start;
        this.end = end;
    }

    public void draw() {
        System.out.println("Line from (" + start.getX() + ", " + start.getY() +
                ") to (" + end.getX() + ", " + end.getY() + ") cm");
        start.draw();
        end.draw();
    }

    public void moveTo(double x1, double y1, double x2, double y2) {
        start.setX(x1);
        start.setY(y1);
        end.setX(x2);
        end.setY(y2);
    }
}
