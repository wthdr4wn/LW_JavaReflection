package task3;

import java.lang.reflect.Method;
import java.util.Arrays;

public class MethodInvoker {

    // Метод, що приймає об'єкт, ім'я методу та список параметрів (varargs)
    public static void invokeMethodByName(Object obj, String methodName, Object... args) throws FunctionNotFoundException {
        Class<?> clazz = obj.getClass();
        Class<?>[] parameterTypes = new Class<?>[args.length];

        // Отримуємо типи переданих аргументів
        for (int i = 0; i < args.length; i++) {
            parameterTypes[i] = args[i].getClass();
        }

        System.out.println("Типи: " + Arrays.toString(parameterTypes).replace("class java.lang.", "")
                + ", значення: " + Arrays.toString(args));

        Method methodToInvoke = null;

        // Шукаємо метод, який збігається за ім'ям та кількістю параметрів
        for (Method method : clazz.getMethods()) {
            if (method.getName().equals(methodName) && method.getParameterCount() == args.length) {
                boolean match = true;
                Class<?>[] methodParamTypes = method.getParameterTypes();

                // Перевіряємо сумісність типів (враховуючи примітиви та їх обгортки)
                for (int i = 0; i < args.length; i++) {
                    Class<?> paramType = methodParamTypes[i];
                    Class<?> argType = parameterTypes[i];
                    if (!paramType.isAssignableFrom(argType) && !isWrapperType(paramType, argType)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    methodToInvoke = method;
                    break;
                }
            }
        }

        // Якщо метод знайдено - викликаємо, інакше - викидаємо виключення
        if (methodToInvoke != null) {
            try {
                Object result = methodToInvoke.invoke(obj, args);
                System.out.println("Результат виклику: " + result + "\n");
            } catch (Exception e) {
                System.out.println("Помилка під час виконання методу: " + e.getMessage());
            }
        } else {
            throw new FunctionNotFoundException("FunctionNotFoundException: Метод '" + methodName + "' не знайдено в об'єкті.");
        }
    }

    // Допоміжний метод для порівняння примітивів (наприклад, double) та їх обгорток (Double)
    private static boolean isWrapperType(Class<?> primitive, Class<?> wrapper) {
        if (primitive == double.class && wrapper == Double.class) return true;
        if (primitive == int.class && wrapper == Integer.class) return true;
        return false;
    }

    public static void main(String[] args) {
        TestMathClass testObj = new TestMathClass();
        System.out.println("TestClass [a=" + testObj.getA() + ", exp(-abs(a)*x)*sin(x)]");

        try {
            // 1. Успішний виклик методу з одним параметром
            invokeMethodByName(testObj, "calculate", 1.0);

            // 2. Успішний виклик перевантаженого методу з двома параметрами
            invokeMethodByName(testObj, "calculate", 1.0, 1);

            // 3. Виклик неіснуючого методу (викличе FunctionNotFoundException)
            invokeMethodByName(testObj, "fakeMethod", 5);

        } catch (FunctionNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }
}

// Тестовий клас для перевірки
class TestMathClass {
    private double a = 1.0;

    public double getA() { return a; }

    // Перший метод
    public double calculate(double x) {
        return Math.exp(-Math.abs(a) * x) * Math.sin(x);
    }

    // Другий (перевантажений) метод
    public double calculate(double x, int y) {
        return Math.exp(-Math.abs(a) * x) * Math.sin(x) * y;
    }
}