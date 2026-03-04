package task2;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ObjectInspector {

    public static void inspectAndInvoke(Object obj) {
        Class<?> clazz = obj.getClass();
        System.out.println("Створення об'єкту...");
        System.out.println("Реальний тип об'єкта: " + clazz.getName());

        System.out.println("\nСтан об'єкту (поля та їх значення):");
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true); // Робимо приватні поля доступними для читання
            try {
                System.out.println(field.getType().getSimpleName() + " " + field.getName() + " = " + field.get(obj));
            } catch (IllegalAccessException e) {
                System.out.println("Немає доступу до поля " + field.getName());
            }
        }

        System.out.println("\nСписок відкритих методів без параметрів:");
        Method[] methods = clazz.getDeclaredMethods();
        List<Method> callableMethods = new ArrayList<>();
        int index = 1;

        for (Method method : methods) {
            // Фільтруємо: тільки public і без параметрів
            if (Modifier.isPublic(method.getModifiers()) && method.getParameterCount() == 0) {
                callableMethods.add(method);
                System.out.println(index + "). " + method.toString());
                index++;
            }
        }

        if (callableMethods.isEmpty()) {
            System.out.println("Немає доступних методів для виклику.");
            return;
        }

        // Взаємодія з користувачем
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nВведіть порядковий номер методу [1," + callableMethods.size() + "]:\n-> ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice >= 1 && choice <= callableMethods.size()) {
                Method selectedMethod = callableMethods.get(choice - 1);
                System.out.println("Виклик методу...");

                // Виклик методу
                Object result = selectedMethod.invoke(obj);

                // Якщо метод щось повертає (не void), виводимо результат
                if (selectedMethod.getReturnType() != void.class) {
                    System.out.println("Результат виклику методу: " + result);
                } else {
                    System.out.println("Метод виконано (нічого не повертає).");
                }
            } else {
                System.out.println("Помилка: Невірний номер.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Помилка: Потрібно ввести число.");
        } catch (Exception e) {
            System.out.println("Помилка під час виклику методу: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Створюємо тестовий об'єкт і передаємо його в наш метод
        MyTestClass testObj = new MyTestClass();
        inspectAndInvoke(testObj);
    }
}