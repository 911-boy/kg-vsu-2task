import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Главное приложение для работы с кривыми Безье
 * Содержит GUI с панелью для отрисовки и кнопками управления
 */
public class BezierApplication extends JFrame {
    private BezierPanel bezierPanel;
    private JButton clearButton;
    private JButton demoButton;
    private JComboBox<String> colorModeComboBox;
    
    /**
     * Конструктор приложения
     */
    public BezierApplication() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        setupFrame();
    }
    
    /**
     * Инициализация компонентов
     */
    private void initializeComponents() {
        bezierPanel = new BezierPanel();
        
        clearButton = new JButton("Очистить");
        clearButton.setToolTipText("Удалить все контрольные точки");
        
        demoButton = new JButton("Демо");
        demoButton.setToolTipText("Создать демонстрационную кривую");
        
        String[] colorModes = {"Обычный", "Радуга", "Теплый", "Холодный"};
        colorModeComboBox = new JComboBox<>(colorModes);
        colorModeComboBox.setToolTipText("Выберите режим отображения цвета");
    }
    
    /**
     * Настройка компоновки компонентов
     */
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Создаем панель управления
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Управление"));
        
        controlPanel.add(new JLabel("Цвет:"));
        controlPanel.add(colorModeComboBox);
        controlPanel.add(Box.createHorizontalStrut(20));
        controlPanel.add(clearButton);
        controlPanel.add(demoButton);
        
        // Добавляем компоненты на форму
        add(controlPanel, BorderLayout.NORTH);
        add(bezierPanel, BorderLayout.CENTER);
        
        // Добавляем информационную панель
        add(createInfoPanel(), BorderLayout.SOUTH);
    }
    
    /**
     * Создать информационную панель
     * @return панель с инструкциями
     */
    private JPanel createInfoPanel() {
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Инструкции"));
        
        JLabel infoLabel = new JLabel(
            "<html>" +
            "<b>Как использовать:</b><br>" +
            "• Кликните мышью для добавления контрольных точек<br>" +
            "• Перетащите существующие точки для их перемещения<br>" +
            "• Используйте кнопки для управления кривой<br>" +
            "• Выберите режим отображения цвета из выпадающего списка" +
            "</html>"
        );
        
        infoPanel.add(infoLabel);
        return infoPanel;
    }
    
    /**
     * Настройка обработчиков событий
     */
    private void setupEventHandlers() {
        // Обработчик кнопки "Очистить"
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bezierPanel.clear();
            }
        });
        
        // Обработчик кнопки "Демо"
        demoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createDemoCurve();
            }
        });
        
        // Обработчик выбора режима цвета
        colorModeComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedMode = (String) colorModeComboBox.getSelectedItem();
                bezierPanel.setColorMode(selectedMode);
            }
        });
    }
    
    /**
     * Настройка главного окна
     */
    private void setupFrame() {
        setTitle("Кривые Безье - Интерактивное приложение");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        
        // Устанавливаем размер окна
        setSize(900, 700);
        
        // Центрируем окно на экране
        setLocationRelativeTo(null);
        
        // Устанавливаем иконку (если есть)
        try {
            setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/icon.png")));
        } catch (Exception e) {
            // Иконка не найдена, продолжаем без неё
        }
    }
    
    /**
     * Создать демонстрационную кривую
     */
    private void createDemoCurve() {
        bezierPanel.clear();
        
        // Добавляем несколько контрольных точек для демонстрации
        bezierPanel.getBezierCurve().addControlPoint(100, 400);
        bezierPanel.getBezierCurve().addControlPoint(200, 200);
        bezierPanel.getBezierCurve().addControlPoint(400, 150);
        bezierPanel.getBezierCurve().addControlPoint(600, 300);
        bezierPanel.getBezierCurve().addControlPoint(700, 450);
        
        bezierPanel.repaint();
    }
    
    /**
     * Главный метод для запуска приложения
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        // Устанавливаем Look and Feel системы
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Если не удалось установить системный L&F, используем по умолчанию
        }
        
        // Создаем и показываем приложение в EDT
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    new BezierApplication().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null, 
                        "Ошибка при запуске приложения: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
