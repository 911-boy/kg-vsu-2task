import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BezierApplication extends JFrame {
    private BezierPanel bezierPanel;
    private JButton clearButton;
    private JButton demoButton;
    private JComboBox<String> colorModeComboBox;
    
    public BezierApplication() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        setupFrame();
    }
    
    private void initializeComponents() {
        bezierPanel = new BezierPanel();
        clearButton = new JButton("Очистить");
        demoButton = new JButton("Демо");
        
        String[] colorModes = {"Обычный", "Радуга", "Теплый", "Холодный"};
        colorModeComboBox = new JComboBox<>(colorModes);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Управление"));
        controlPanel.add(new JLabel("Цвет:"));
        controlPanel.add(colorModeComboBox);
        controlPanel.add(Box.createHorizontalStrut(20));
        controlPanel.add(clearButton);
        controlPanel.add(demoButton);
        
        add(controlPanel, BorderLayout.NORTH);
        add(bezierPanel, BorderLayout.CENTER);
        add(createInfoPanel(), BorderLayout.SOUTH);
    }
    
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
    
    private void setupEventHandlers() {
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bezierPanel.clear();
            }
        });
        
        demoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createDemoCurve();
            }
        });
        
        colorModeComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedMode = (String) colorModeComboBox.getSelectedItem();
                bezierPanel.setColorMode(selectedMode);
            }
        });
    }
    
    private void setupFrame() {
        setTitle("Кривые Безье - Интерактивное приложение");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        setSize(900, 700);
        setLocationRelativeTo(null);
        
        try {
            setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/icon.png")));
        } catch (Exception e) {
            // Иконка не найдена
        }
    }
    
    private void createDemoCurve() {
        bezierPanel.clear();
        bezierPanel.getBezierCurve().addControlPoint(100, 400);
        bezierPanel.getBezierCurve().addControlPoint(200, 200);
        bezierPanel.getBezierCurve().addControlPoint(400, 150);
        bezierPanel.getBezierCurve().addControlPoint(600, 300);
        bezierPanel.getBezierCurve().addControlPoint(700, 450);
        bezierPanel.repaint();
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Используем стандартный L&F
        }
        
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
