package task3;

// Власне виключення, яке ми викидатимемо, якщо метод не знайдено
public class FunctionNotFoundException extends Exception {
    public FunctionNotFoundException(String message) {
        super(message);
    }
}