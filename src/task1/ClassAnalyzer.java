package task1;

import java.lang.reflect.*;
import java.util.Scanner;

public class ClassAnalyzer {

    // Метод, який приймає рядок і отримує об'єкт типу Class
    public static String analyzeClass(String className) {
        try {
            Class<?> clazz = Class.forName(className);
            return analyzeClass(clazz);
        } catch (ClassNotFoundException e) {
            return "Клас не знайдено: " + className;
        }
    }

    // Метод, який приймає об'єкт типу Class і повертає опис
    public static String analyzeClass(Class<?> clazz) {
        StringBuilder sb = new StringBuilder();

        // Ім'я пакета
        if (clazz.getPackage() != null) {
            sb.append("package ").append(clazz.getPackage().getName()).append(";\n\n");
        }

        // Модифікатори та ім'я класу
        sb.append(Modifier.toString(clazz.getModifiers())).append(" ");
        if (!clazz.isPrimitive() && !clazz.isInterface() && !clazz.isEnum() && !clazz.isArray()) {
            sb.append("class ");
        }
        sb.append(clazz.getSimpleName());

        // Базовий клас
        Class<?> superclass = clazz.getSuperclass();
        if (superclass != null && superclass != Object.class) {
            sb.append(" extends ").append(superclass.getSimpleName());
        }

        // Список реалізованих інтерфейсів
        Class<?>[] interfaces = clazz.getInterfaces();
        if (interfaces.length > 0) {
            sb.append(" implements ");
            for (int i = 0; i < interfaces.length; i++) {
                sb.append(interfaces[i].getSimpleName());
                if (i < interfaces.length - 1) sb.append(", ");
            }
        }
        sb.append(" {\n\n");

        // Список усіх полів
        sb.append("\t// Поля\n");
        for (Field field : clazz.getDeclaredFields()) {
            sb.append("\t").append(Modifier.toString(field.getModifiers())).append(" ")
                    .append(field.getType().getSimpleName()).append(" ")
                    .append(field.getName()).append(";\n");
        }
        sb.append("\n");

        // Список конструкторів
        sb.append("\t// Конструктори\n");
        for (Constructor<?> constructor : clazz.getDeclaredConstructors()) {
            sb.append("\t").append(Modifier.toString(constructor.getModifiers())).append(" ")
                    .append(clazz.getSimpleName()).append("(");
            Parameter[] parameters = constructor.getParameters();
            for (int i = 0; i < parameters.length; i++) {
                sb.append(parameters[i].getType().getSimpleName()).append(" par").append(i);
                if (i < parameters.length - 1) sb.append(", ");
            }
            sb.append(");\n");
        }
        sb.append("\n");

        // Список методів
        sb.append("\t// Методи\n");
        for (Method method : clazz.getDeclaredMethods()) {
            sb.append("\t").append(Modifier.toString(method.getModifiers())).append(" ")
                    .append(method.getReturnType().getSimpleName()).append(" ")
                    .append(method.getName()).append("(");
            Parameter[] parameters = method.getParameters();
            for (int i = 0; i < parameters.length; i++) {
                sb.append(parameters[i].getType().getSimpleName()).append(" par").append(i);
                if (i < parameters.length - 1) sb.append(", ");
            }
            sb.append(");\n");
        }

        sb.append("}\n");
        return sb.toString();
    }

    // Консольна програма для перевірки роботи
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Type Java class full name (for example java.lang.String)\n-> ");
        String className = scanner.nextLine();

        System.out.println(analyzeClass(className));
    }
}