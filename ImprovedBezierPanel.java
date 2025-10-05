import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Улучшенная панель для отрисовки кривых Безье
 * Использует контроллер для разделения логики и представления
 */
public class ImprovedBezierPanel extends JPanel {
    private BezierController controller;
    private List<Point> curvePoints;
    private int selectedPointIndex = -1;
    private boolean isDragging = false;
    private static final int POINT_RADIUS = 8;
    private static final int CURVE_SEGMENTS = 100;
    
    /**
     * Конструктор панели
     * @param controller контроллер для управления кривыми
     */
    public ImprovedBezierPanel(BezierController controller) {
        this.controller = controller;
        this.curvePoints = new ArrayList<>();
        
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.WHITE);
        
        addMouseListeners();
    }
    
    /**
     * Добавить обработчики событий мыши
     */
    private void addMouseListeners() {
        MouseAdapter mouseAdapter = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleMousePressed(e);
            }
            
            @Override
            public void mouseDragged(MouseEvent e) {
                handleMouseDragged(e);
            }
            
            @Override
            public void mouseReleased(MouseEvent e) {
                handleMouseReleased(e);
            }
        };
        
        addMouseListener(mouseAdapter);
        addMouseMotionListener(mouseAdapter);
    }
    
    /**
     * Обработка нажатия мыши
     * @param e событие мыши
     */
    private void handleMousePressed(MouseEvent e) {
        // Проверяем, кликнули ли по существующей контрольной точке
        selectedPointIndex = controller.findControlPointAt(e.getX(), e.getY(), POINT_RADIUS);
        
        if (selectedPointIndex != -1) {
            // Начинаем перетаскивание существующей точки
            isDragging = true;
        } else {
            // Добавляем новую контрольную точку
            controller.addControlPoint(e.getX(), e.getY());
            updateCurve();
        }
        
        repaint();
    }
    
    /**
     * Обработка перетаскивания мыши
     * @param e событие мыши
     */
    private void handleMouseDragged(MouseEvent e) {
        if (isDragging && selectedPointIndex != -1) {
            // Обновляем позицию перетаскиваемой точки
            controller.updateControlPoint(selectedPointIndex, e.getX(), e.getY());
            updateCurve();
            repaint();
        }
    }
    
    /**
     * Обработка отпускания мыши
     * @param e событие мыши
     */
    private void handleMouseReleased(MouseEvent e) {
        isDragging = false;
        selectedPointIndex = -1;
    }
    
    /**
     * Обновить точки кривой для отрисовки
     */
    private void updateCurve() {
        BezierCurve curve = controller.getBezierCurve();
        if (curve.isValid()) {
            curvePoints = curve.generateCurvePoints(CURVE_SEGMENTS);
        } else {
            curvePoints.clear();
        }
    }
    
    /**
     * Очистить все точки
     */
    public void clear() {
        controller.clear();
        curvePoints.clear();
        repaint();
    }
    
    /**
     * Создать демонстрационную кривую
     */
    public void createDemoCurve() {
        controller.createDemoCurve();
        updateCurve();
        repaint();
    }
    
    /**
     * Установить режим цвета
     * @param colorMode режим цвета
     */
    public void setColorMode(ColorMode colorMode) {
        controller.setColorMode(colorMode);
        repaint();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        // Включаем сглаживание для лучшего качества отрисовки
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Отрисовка кривой Безье
        drawBezierCurve(g2d);
        
        // Отрисовка контрольных точек
        drawControlPoints(g2d);
        
        // Отрисовка соединительных линий между контрольными точками
        drawControlLines(g2d);
    }
    
    /**
     * Отрисовать кривую Безье с интерполяцией цвета
     * @param g2d графический контекст
     */
    private void drawBezierCurve(Graphics2D g2d) {
        if (curvePoints.size() < 2) {
            return;
        }
        
        g2d.setStroke(new BasicStroke(3.0f));
        
        // Отрисовываем кривую с интерполяцией цвета
        for (int i = 0; i < curvePoints.size() - 1; i++) {
            Point p1 = curvePoints.get(i);
            Point p2 = curvePoints.get(i + 1);
            
            // Вычисляем параметр t для интерполяции цвета
            double t = (double) i / (curvePoints.size() - 1);
            
            // Получаем цвет от контроллера
            Color segmentColor = controller.getColorForParameter(t);
            g2d.setColor(segmentColor);
            
            // Рисуем сегмент кривой
            g2d.drawLine((int) p1.getX(), (int) p1.getY(),
                        (int) p2.getX(), (int) p2.getY());
        }
    }
    
    /**
     * Отрисовать контрольные точки
     * @param g2d графический контекст
     */
    private void drawControlPoints(Graphics2D g2d) {
        BezierCurve curve = controller.getBezierCurve();
        
        for (int i = 0; i < curve.getControlPointCount(); i++) {
            Point controlPoint = curve.getControlPoint(i);
            
            // Выбираем цвет в зависимости от того, выбрана ли точка
            if (i == selectedPointIndex) {
                g2d.setColor(Color.GREEN);
            } else {
                g2d.setColor(Color.RED);
            }
            
            // Рисуем круг для контрольной точки
            int x = (int) (controlPoint.getX() - POINT_RADIUS / 2);
            int y = (int) (controlPoint.getY() - POINT_RADIUS / 2);
            g2d.fillOval(x, y, POINT_RADIUS, POINT_RADIUS);
            
            // Рисуем обводку
            g2d.setColor(Color.BLACK);
            g2d.drawOval(x, y, POINT_RADIUS, POINT_RADIUS);
            
            // Рисуем номер точки
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 10));
            String label = String.valueOf(i);
            FontMetrics fm = g2d.getFontMetrics();
            int labelX = x + (POINT_RADIUS - fm.stringWidth(label)) / 2;
            int labelY = y + (POINT_RADIUS + fm.getAscent()) / 2 - 2;
            g2d.drawString(label, labelX, labelY);
        }
    }
    
    /**
     * Отрисовать соединительные линии между контрольными точками
     * @param g2d графический контекст
     */
    private void drawControlLines(Graphics2D g2d) {
        BezierCurve curve = controller.getBezierCurve();
        
        if (curve.getControlPointCount() < 2) {
            return;
        }
        
        g2d.setColor(Color.GRAY);
        g2d.setStroke(new BasicStroke(1.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 0, new float[]{5, 5}, 0));
        
        // Рисуем пунктирные линии между соседними контрольными точками
        for (int i = 0; i < curve.getControlPointCount() - 1; i++) {
            Point p1 = curve.getControlPoint(i);
            Point p2 = curve.getControlPoint(i + 1);
            
            g2d.drawLine((int) p1.getX(), (int) p1.getY(),
                        (int) p2.getX(), (int) p2.getY());
        }
    }
}
