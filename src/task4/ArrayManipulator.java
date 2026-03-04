package task4;

import java.lang.reflect.Array;

public class ArrayManipulator {

    // Створення масиву або матриці будь-якого типу та розмірності
    public static Object createArray(Class<?> type, int... dimensions) {
        return Array.newInstance(type, dimensions);
    }

    // Зміна розміру одновимірного масиву зі збереженням даних
    public static Object resizeArray(Object oldArray, int newSize) {
        Class<?> elementType = oldArray.getClass().getComponentType();
        Object newArray = Array.newInstance(elementType, newSize);

        int preserveLength = Math.min(Array.getLength(oldArray), newSize);
        if (preserveLength > 0) {
            // Швидке копіювання масивів системним методом
            System.arraycopy(oldArray, 0, newArray, 0, preserveLength);
        }
        return newArray;
    }

    // Зміна розміру матриці (двовимірного масиву) зі збереженням даних
    public static Object resizeMatrix(Object oldMatrix, int newRows, int newCols) {
        Class<?> rowType = oldMatrix.getClass().getComponentType().getComponentType();
        Object newMatrix = Array.newInstance(rowType, newRows, newCols);

        int preserveRows = Math.min(Array.getLength(oldMatrix), newRows);
        for (int i = 0; i < preserveRows; i++) {
            Object oldRow = Array.get(oldMatrix, i);
            Object newRow = Array.get(newMatrix, i);
            int preserveCols = Math.min(Array.getLength(oldRow), newCols);
            if (preserveCols > 0) {
                System.arraycopy(oldRow, 0, newRow, 0, preserveCols);
            }
        }
        return newMatrix;
    }

    // Рекурсивний метод для красивого виведення масиву/матриці в рядок
    public static String arrayToString(Object array) {
        if (array == null) return "null";
        if (!array.getClass().isArray()) return array.toString();

        Class<?> type = array.getClass();
        String typeName = type.getComponentType().getName();

        // Якщо це двовимірний масив (матриця)
        if (type.getComponentType().isArray()) {
            int rows = Array.getLength(array);
            int cols = rows > 0 ? Array.getLength(Array.get(array, 0)) : 0;
            String typeStr = type.getComponentType().getComponentType().getName() + "[" + rows + "][" + cols + "] = ";

            StringBuilder sb = new StringBuilder(typeStr).append("{\n");
            for (int i = 0; i < rows; i++) {
                Object row = Array.get(array, i);
                sb.append("  ").append(arrayToString(row));
                if (i < rows - 1) sb.append(",\n");
            }
            sb.append("\n}");
            return sb.toString();

        } else {
            // Якщо це одновимірний масив
            int length = Array.getLength(array);
            StringBuilder sb = new StringBuilder(typeName).append("[").append(length).append("] = {");
            for (int i = 0; i < length; i++) {
                Object val = Array.get(array, i);
                sb.append(val == null ? "null" : val.toString());
                if (i < length - 1) sb.append(", ");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        // 1. Створення масивів (примітивних і типів-посилань)
        Object intArray = createArray(int.class, 2);
        Object strArray = createArray(String.class, 3);
        Object doubleArray = createArray(Double.class, 5);

        System.out.println(arrayToString(intArray));
        System.out.println(arrayToString(strArray));
        System.out.println(arrayToString(doubleArray));
        System.out.println("\n-------------------------\n");

        // 2. Створення матриці
        Object intMatrix = createArray(int.class, 3, 5);

        // Заповнимо матрицю даними для наочності (як у методичці)
        for (int i = 0; i < 3; i++) {
            Object row = Array.get(intMatrix, i);
            for (int j = 0; j < 5; j++) {
                Array.setInt(row, j, i * 10 + j);
            }
        }
        System.out.println(arrayToString(intMatrix));
        System.out.println("\n--- Збільшуємо розмір до 4x6 ---\n");

        // 3. Зміна розміру матриці (збільшення)
        Object expandedMatrix = resizeMatrix(intMatrix, 4, 6);
        System.out.println(arrayToString(expandedMatrix));
        System.out.println("\n--- Зменшуємо розмір до 2x2 ---\n");

        // 4. Зміна розміру матриці (зменшення)
        Object shrinkedMatrix = resizeMatrix(expandedMatrix, 2, 2);
        System.out.println(arrayToString(shrinkedMatrix));
    }
}