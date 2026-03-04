package extra1;

import java.lang.reflect.*;
import java.util.Scanner;

public class InteractiveBuilder {
    private static Scanner scanner = new Scanner(System.in);

    // Метод для рекурсивного створення об'єкта
    public static Object createObjectInteractive(Class<?> clazz) throws Exception {
        System.out.println("The beginning of creation of the " + clazz.getSimpleName() + " object");

        // Базовий випадок рекурсії: якщо це примітив або рядок, вводимо з клавіатури
        if (clazz == int.class || clazz == Integer.class) {
            System.out.print("Input int value: ");
            int val = Integer.parseInt(scanner.nextLine());
            System.out.println("The end of creation of the int object\n");
            return val;
        } else if (clazz == double.class || clazz == Double.class) {
            System.out.print("Input double value: ");
            double val = Double.parseDouble(scanner.nextLine());
            System.out.println("The end of creation of the double object\n");
            return val;
        } else if (clazz == String.class) {
            System.out.print("Input String value: ");
            String val = scanner.nextLine();
            System.out.println("The end of creation of the String object\n");
            return val;
        }

        // Якщо це складний об'єкт, отримуємо його конструктори
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();
        for (int i = 0; i < constructors.length; i++) {
            System.out.println((i + 1) + "). " + constructors[i].toString());
        }

        System.out.print("Input the Number of Constructor [1," + constructors.length + "]:\n-> ");
        int consChoice = Integer.parseInt(scanner.nextLine()) - 1;
        Constructor<?> constructor = constructors[consChoice];
        constructor.setAccessible(true);

        // Дізнаємося, які параметри потрібні цьому конструктору
        Class<?>[] paramTypes = constructor.getParameterTypes();
        Object[] initArgs = new Object[paramTypes.length];

        if (paramTypes.length > 0) {
            System.out.println("Parameters of the Constructor:");
            for (int i = 0; i < paramTypes.length; i++) {
                // РЕКУРСІЯ: створюємо кожен параметр окремо
                initArgs[i] = createObjectInteractive(paramTypes[i]);
            }
        }

        // Створюємо сам об'єкт
        Object instance = constructor.newInstance(initArgs);
        System.out.println("The end of creation of the " + clazz.getSimpleName() + " object\n");
        return instance;
    }

    // Виведення стану об'єкта
    public static void printObjectState(Object obj) {
        if (obj == null) return;
        System.out.println("Object state (" + obj.getClass().getSimpleName() + "):");
        for (Field field : obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                System.out.println(field.getName() + ": " + field.get(obj));
            } catch (IllegalAccessException e) {
                System.out.println(field.getName() + ": [access denied]");
            }
        }
        System.out.println("--------------------------------------------------");
    }

    // Динамічний виклик методу
    public static void invokeMethodInteractive(Object obj) throws Exception {
        Method[] methods = obj.getClass().getDeclaredMethods();
        if (methods.length == 0) {
            System.out.println("Клас не має оголошених методів.");
            return;
        }

        System.out.println("List of methods:");
        for (int i = 0; i < methods.length; i++) {
            System.out.println((i + 1) + "). " + methods[i].toString());
        }

        System.out.print("Input the Number of Method to invoke [1," + methods.length + "]:\n-> ");
        int methodChoice = Integer.parseInt(scanner.nextLine()) - 1;
        Method method = methods[methodChoice];
        method.setAccessible(true);

        Class<?>[] paramTypes = method.getParameterTypes();
        Object[] args = new Object[paramTypes.length];

        if (paramTypes.length > 0) {
            System.out.println("Parameters of the Method:");
            for (int i = 0; i < paramTypes.length; i++) {
                args[i] = createObjectInteractive(paramTypes[i]);
            }
        }

        System.out.println("Invoking method...");
        Object result = method.invoke(obj, args);
        if (method.getReturnType() != void.class) {
            System.out.println("Result: " + result);
        } else {
            System.out.println("Method executed successfully (returns void).");
        }
    }

    public static void main(String[] args) {
        System.out.println("Test Object Creation");
        System.out.print("Input class name (for example, extra1.CheckNext):\n-> ");
        String className = scanner.nextLine();

        try {
            Class<?> clazz = Class.forName(className);

            // 1. Створюємо об'єкт
            Object obj = createObjectInteractive(clazz);

            // 2. Виводимо стан
            printObjectState(obj);

            // 3. Викликаємо метод
            invokeMethodInteractive(obj);

            // 4. Знову виводимо стан (щоб побачити, чи змінився він)
            printObjectState(obj);

        } catch (Exception e) {
            System.out.println("Сталася помилка: " + e.getMessage());
        }
    }
}