import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Панель для отрисовки и взаимодействия с кривыми Безье
 * Поддерживает добавление контрольных точек кликом мыши
 */
public class BezierPanel extends JPanel {
    private BezierCurve bezierCurve;
    private List<Point> curvePoints;
    private int selectedPointIndex = -1;
    private boolean isDragging = false;
    private static final int POINT_RADIUS = 8;
    private static final int CURVE_SEGMENTS = 100;
    private String colorMode = "Обычный"; // Режим отображения цвета
    
    /**
     * Конструктор панели
     */
    public BezierPanel() {
        this.bezierCurve = new BezierCurve();
        this.curvePoints = new ArrayList<>();
        
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.WHITE);
        
        // Добавляем обработчики событий мыши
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
        Point clickPoint = new Point(e.getX(), e.getY());
        
        // Проверяем, кликнули ли по существующей контрольной точке
        selectedPointIndex = findControlPointAt(clickPoint);
        
        if (selectedPointIndex != -1) {
            // Начинаем перетаскивание существующей точки
            isDragging = true;
        } else {
            // Добавляем новую контрольную точку
            bezierCurve.addControlPoint(clickPoint);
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
            Point controlPoint = bezierCurve.getControlPoint(selectedPointIndex);
            controlPoint.setPosition(e.getX(), e.getY());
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
     * Найти индекс контрольной точки в заданной позиции
     * @param point позиция для поиска
     * @return индекс точки или -1, если не найдена
     */
    private int findControlPointAt(Point point) {
        for (int i = 0; i < bezierCurve.getControlPointCount(); i++) {
            Point controlPoint = bezierCurve.getControlPoint(i);
            if (controlPoint.isNear(point, POINT_RADIUS)) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Обновить точки кривой для отрисовки
     */
    private void updateCurve() {
        if (bezierCurve.isValid()) {
            curvePoints = bezierCurve.generateCurvePoints(CURVE_SEGMENTS);
        } else {
            curvePoints.clear();
        }
    }
    
    /**
     * Очистить все точки
     */
    public void clear() {
        bezierCurve.clear();
        curvePoints.clear();
        repaint();
    }
    
    /**
     * Получить текущую кривую Безье
     * @return кривая Безье
     */
    public BezierCurve getBezierCurve() {
        return bezierCurve;
    }
    
    /**
     * Установить режим отображения цвета
     * @param colorMode режим цвета
     */
    public void setColorMode(String colorMode) {
        this.colorMode = colorMode;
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
            
            // Получаем цвет в зависимости от режима
            Color segmentColor = getColorForParameter(t);
            g2d.setColor(segmentColor);
            
            // Рисуем сегмент кривой
            g2d.drawLine((int) p1.getX(), (int) p1.getY(),
                        (int) p2.getX(), (int) p2.getY());
        }
    }
    
    /**
     * Получить цвет для заданного параметра t в зависимости от режима
     * @param t параметр от 0.0 до 1.0
     * @return цвет для отрисовки
     */
    private Color getColorForParameter(double t) {
        switch (colorMode) {
            case "Радуга":
                return ColorInterpolator.rainbow(t);
            case "Теплый":
                return ColorInterpolator.warm(t);
            case "Холодный":
                return ColorInterpolator.cool(t);
            case "Обычный":
            default:
                // Линейная интерполяция от синего к красному
                return ColorInterpolator.interpolate(Color.BLUE, Color.RED, t);
        }
    }
    
    /**
     * Отрисовать контрольные точки
     * @param g2d графический контекст
     */
    private void drawControlPoints(Graphics2D g2d) {
        for (int i = 0; i < bezierCurve.getControlPointCount(); i++) {
            Point controlPoint = bezierCurve.getControlPoint(i);
            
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
        if (bezierCurve.getControlPointCount() < 2) {
            return;
        }
        
        g2d.setColor(Color.GRAY);
        g2d.setStroke(new BasicStroke(1.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 0, new float[]{5, 5}, 0));
        
        // Рисуем пунктирные линии между соседними контрольными точками
        for (int i = 0; i < bezierCurve.getControlPointCount() - 1; i++) {
            Point p1 = bezierCurve.getControlPoint(i);
            Point p2 = bezierCurve.getControlPoint(i + 1);
            
            g2d.drawLine((int) p1.getX(), (int) p1.getY(),
                        (int) p2.getX(), (int) p2.getY());
        }
    }
}
