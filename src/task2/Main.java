package task2;

public class Main {
    public static void main(String[] args) {
        // Створюємо точки (пікселі)
        Point p1 = new Point(100, 200);
        Point p2 = new Point(300, 400);

        // Адаптуємо точки для роботи з лінією (сантиметри)
        IPointDouble adaptedP1 = new PointAdapter(p1);
        IPointDouble adaptedP2 = new PointAdapter(p2);

        // Створюємо лінію з адаптованими точками
        Line line = new Line(adaptedP1, adaptedP2);

        System.out.println("=== Малювання лінії ===");
        line.draw();

        System.out.println("\n=== Переміщення лінії (в см) ===");
        line.moveTo(5.0, 5.0, 10.0, 10.0);
        line.draw();
    }
}

