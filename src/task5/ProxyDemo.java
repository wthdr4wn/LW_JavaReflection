package task5;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

// Інтерфейс для математичних функцій (як вимагається в методичці)
interface Evaluatable {
    Double evalf(Double x);
}

// Перша функція: exp(-a*x)*sin(x)
class Function1 implements Evaluatable {
    private double a;
    public Function1(double a) { this.a = a; }

    @Override
    public Double evalf(Double x) {
        return Math.exp(-Math.abs(a) * x) * Math.sin(x);
    }

    @Override
    public String toString() {
        return "Exp(-" + a + "*x)*sin(x)";
    }
}

// Друга функція: x^2
class Function2 implements Evaluatable {
    @Override
    public Double evalf(Double x) {
        return x * x;
    }

    @Override
    public String toString() {
        return "x*x";
    }
}

// Обробник для профілювання (вимірює час виконання)
class ProfilingHandler implements InvocationHandler {
    private Object target; // Справжній об'єкт

    public ProfilingHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        long start = System.nanoTime(); // Засікаємо час
        Object result = method.invoke(target, args); // Викликаємо реальний метод
        long end = System.nanoTime(); // Зупиняємо таймер

        System.out.println("[" + target.toString() + "]." + method.getName() + " took " + (end - start) + " ns");
        return result;
    }
}

// Обробник для трасування (виводить ім'я, параметри та результат)
class TracingHandler implements InvocationHandler {
    private Object target;

    public TracingHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        Object result = method.invoke(target, args);
        System.out.println("[" + target.toString() + "]." + method.getName() + "(" + args[0] + ") = " + result);
        return result;
    }
}

public class ProxyDemo {
    // Універсальний метод для зручного створення проксі-об'єкта
    @SuppressWarnings("unchecked")
    public static <T> T createProxy(T target, InvocationHandler handler) {
        return (T) Proxy.newProxyInstance(
                target.getClass().getClassLoader(),
                target.getClass().getInterfaces(),
                handler
        );
    }

    public static void main(String[] args) {
        // Створюємо реальні об'єкти функцій
        Evaluatable f1 = new Function1(12.5);
        Evaluatable f2 = new Function2();

        System.out.println("--- Профілювання (час виконання) ---");
        Evaluatable profiledF1 = createProxy(f1, new ProfilingHandler(f1));
        Evaluatable profiledF2 = createProxy(f2, new ProfilingHandler(f2));

        // Викликаємо метод через проксі
        profiledF1.evalf(1.0);
        profiledF2.evalf(1.0);

        System.out.println("\n--- Трасування (аргументи та результат) ---");
        Evaluatable tracedF1 = createProxy(f1, new TracingHandler(f1));
        Evaluatable tracedF2 = createProxy(f2, new TracingHandler(f2));

        // Викликаємо метод через проксі
        tracedF1.evalf(1.0);
        tracedF2.evalf(1.0);
    }
}