package task2;

public class MyTestClass {
    // Приватні поля
    private double x = 3.0;
    private double y = 4.0;
    public String name = "TestObject";

    // Відкритий метод без параметрів 1
    public double calculateDistance() {
        return Math.sqrt(x * x + y * y);
    }

    // Відкритий метод без параметрів 2
    public void printData() {
        System.out.println("Дані об'єкта: name=" + name + ", x=" + x + ", y=" + y);
    }

    // Метод з параметрами (не повинен бути доступний для виклику за умовою)
    public void setCoordinates(double newX, double newY) {
        this.x = newX;
        this.y = newY;
    }

    // Приватний метод (не повинен бути в списку)
    private void hiddenMethod() {
        System.out.println("Це приватний метод");
    }
}