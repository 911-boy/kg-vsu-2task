import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

// Панель для отрисовки и взаимодействия с кривыми Безье
public class BezierPanel extends JPanel {
    private BezierCurve bezierCurve;
    private List<Point> curvePoints;
    private int selectedPointIndex = -1;
    private boolean isDragging = false;
    private static final int POINT_RADIUS = 8;
    private static final int CURVE_SEGMENTS = 100;
    private String colorMode = "Обычный";
    
    public BezierPanel() {
        this.bezierCurve = new BezierCurve();
        this.curvePoints = new ArrayList<>();
        
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.WHITE);
        
        addMouseListeners();
    }
    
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
    
    private void handleMousePressed(MouseEvent e) {
        Point clickPoint = new Point(e.getX(), e.getY());
        
        selectedPointIndex = findControlPointAt(clickPoint);
        
        if (selectedPointIndex != -1) {
            isDragging = true;
        } else {
            bezierCurve.addControlPoint(clickPoint);
            updateCurve();
        }
        
        repaint();
    }
    
    private void handleMouseDragged(MouseEvent e) {
        if (isDragging && selectedPointIndex != -1) {
            Point controlPoint = bezierCurve.getControlPoint(selectedPointIndex);
            controlPoint.setPosition(e.getX(), e.getY());
            updateCurve();
            repaint();
        }
    }
    
    private void handleMouseReleased(MouseEvent e) {
        isDragging = false;
        selectedPointIndex = -1;
    }
    
    private int findControlPointAt(Point point) {
        for (int i = 0; i < bezierCurve.getControlPointCount(); i++) {
            Point controlPoint = bezierCurve.getControlPoint(i);
            if (controlPoint.isNear(point, POINT_RADIUS)) {
                return i;
            }
        }
        return -1;
    }
    
    private void updateCurve() {
        if (bezierCurve.isValid()) {
            curvePoints = bezierCurve.generateCurvePoints(CURVE_SEGMENTS);
        } else {
            curvePoints.clear();
        }
    }
    
    public void clear() {
        bezierCurve.clear();
        curvePoints.clear();
        repaint();
    }
    
    public BezierCurve getBezierCurve() {
        return bezierCurve;
    }
    
    public void setColorMode(String colorMode) {
        this.colorMode = colorMode;
        repaint();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        drawBezierCurve(g2d);
        drawControlPoints(g2d);
        drawControlLines(g2d);
    }
    
    private void drawBezierCurve(Graphics2D g2d) {
        if (curvePoints.size() < 2) {
            return;
        }
        
        g2d.setStroke(new BasicStroke(3.0f));
        
        for (int i = 0; i < curvePoints.size() - 1; i++) {
            Point p1 = curvePoints.get(i);
            Point p2 = curvePoints.get(i + 1);
            
            double t = (double) i / (curvePoints.size() - 1);
            Color segmentColor = getColorForParameter(t);
            g2d.setColor(segmentColor);
            
            g2d.drawLine((int) p1.getX(), (int) p1.getY(),
                        (int) p2.getX(), (int) p2.getY());
        }
    }
    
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
                return ColorInterpolator.interpolate(Color.BLUE, Color.RED, t);
        }
    }
    
    private void drawControlPoints(Graphics2D g2d) {
        for (int i = 0; i < bezierCurve.getControlPointCount(); i++) {
            Point controlPoint = bezierCurve.getControlPoint(i);
            
            if (i == selectedPointIndex) {
                g2d.setColor(Color.GREEN);
            } else {
                g2d.setColor(Color.RED);
            }
            
            int x = (int) (controlPoint.getX() - POINT_RADIUS / 2);
            int y = (int) (controlPoint.getY() - POINT_RADIUS / 2);
            g2d.fillOval(x, y, POINT_RADIUS, POINT_RADIUS);
            
            g2d.setColor(Color.BLACK);
            g2d.drawOval(x, y, POINT_RADIUS, POINT_RADIUS);
            
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 10));
            String label = String.valueOf(i);
            FontMetrics fm = g2d.getFontMetrics();
            int labelX = x + (POINT_RADIUS - fm.stringWidth(label)) / 2;
            int labelY = y + (POINT_RADIUS + fm.getAscent()) / 2 - 2;
            g2d.drawString(label, labelX, labelY);
        }
    }
    
    private void drawControlLines(Graphics2D g2d) {
        if (bezierCurve.getControlPointCount() < 2) {
            return;
        }
        
        g2d.setColor(Color.GRAY);
        g2d.setStroke(new BasicStroke(1.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 0, new float[]{5, 5}, 0));
        
        for (int i = 0; i < bezierCurve.getControlPointCount() - 1; i++) {
            Point p1 = bezierCurve.getControlPoint(i);
            Point p2 = bezierCurve.getControlPoint(i + 1);
            
            g2d.drawLine((int) p1.getX(), (int) p1.getY(),
                        (int) p2.getX(), (int) p2.getY());
        }
    }
}
