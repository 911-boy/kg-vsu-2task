import java.util.ArrayList;
import java.util.List;

// Класс для работы с кривыми Безье
public class BezierCurve {
    private List<Point> controlPoints;
    
    public BezierCurve(List<Point> controlPoints) {
        this.controlPoints = new ArrayList<>(controlPoints);
    }
    
    public BezierCurve() {
        this.controlPoints = new ArrayList<>();
    }
    
    public void addControlPoint(Point point) {
        controlPoints.add(point);
    }
    
    public void addControlPoint(double x, double y) {
        controlPoints.add(new Point(x, y));
    }
    
    public void removeControlPoint(int index) {
        if (index >= 0 && index < controlPoints.size()) {
            controlPoints.remove(index);
        }
    }
    
    public Point getControlPoint(int index) {
        if (index >= 0 && index < controlPoints.size()) {
            return controlPoints.get(index);
        }
        return null;
    }
    
    public int getControlPointCount() {
        return controlPoints.size();
    }
    
    public List<Point> getControlPoints() {
        return new ArrayList<>(controlPoints);
    }
    
    // Формула кривой Безье: B(t) = Σ C(n,i) * (1-t)^(n-i) * t^i * P_i
    public Point getPoint(double t) {
        if (controlPoints.isEmpty()) {
            return new Point(0, 0);
        }
        
        if (controlPoints.size() == 1) {
            return new Point(controlPoints.get(0).getX(), controlPoints.get(0).getY());
        }
        
        t = Math.max(0.0, Math.min(1.0, t));
        
        int n = controlPoints.size() - 1;
        double x = 0.0;
        double y = 0.0;
        
        for (int i = 0; i <= n; i++) {
            double binomialCoeff = binomialCoefficient(n, i);
            double term = binomialCoeff * Math.pow(1 - t, n - i) * Math.pow(t, i);
            
            Point controlPoint = controlPoints.get(i);
            x += term * controlPoint.getX();
            y += term * controlPoint.getY();
        }
        
        return new Point(x, y);
    }
    
    private int binomialCoefficient(int n, int k) {
        if (k > n - k) {
            k = n - k;
        }
        
        int result = 1;
        for (int i = 0; i < k; i++) {
            result = result * (n - i) / (i + 1);
        }
        
        return result;
    }
    
    public List<Point> generateCurvePoints(int segments) {
        List<Point> curvePoints = new ArrayList<>();
        
        for (int i = 0; i <= segments; i++) {
            double t = (double) i / segments;
            curvePoints.add(getPoint(t));
        }
        
        return curvePoints;
    }
    
    public boolean isValid() {
        return controlPoints.size() >= 2;
    }
    
    public void clear() {
        controlPoints.clear();
    }
    
    @Override
    public String toString() {
        return String.format("BezierCurve with %d control points", controlPoints.size());
    }
}
