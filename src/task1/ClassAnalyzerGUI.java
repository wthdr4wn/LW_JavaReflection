package task1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ClassAnalyzerGUI extends JFrame {

    private JTextField classNameField;
    private JTextArea resultArea;

    public ClassAnalyzerGUI() {
        setTitle("Аналізатор класу");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Центруємо вікно на екрані

        // Основна панель
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        // Панель для вводу імені класу
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        inputPanel.add(new JLabel("Введіть повне ім'я класу:"));
        classNameField = new JTextField(30);
        classNameField.setText("java.lang.String"); // Значення за замовчуванням
        inputPanel.add(classNameField);
        mainPanel.add(inputPanel, BorderLayout.NORTH);

        // Текстова область для виводу результату
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Панель з кнопками
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        JButton analyzeButton = new JButton("Аналіз");
        JButton clearButton = new JButton("Очистити");
        JButton exitButton = new JButton("Завершити");

        buttonPanel.add(analyzeButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Обробники подій для кнопок
        analyzeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String className = classNameField.getText().trim();
                if (!className.isEmpty()) {
                    // Використовуємо наш метод з консольної версії!
                    String result = ClassAnalyzer.analyzeClass(className);
                    resultArea.setText(result);
                    // Переміщуємо скрол на початок
                    resultArea.setCaretPosition(0);
                }
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resultArea.setText("");
                classNameField.setText("");
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        // Запуск GUI у потоці диспетчеризації подій (потоці GUI)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ClassAnalyzerGUI().setVisible(true);
            }
        });
    }
}