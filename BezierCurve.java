import java.util.ArrayList;
import java.util.List;

/**
 * Класс для работы с кривыми Безье
 * Реализует алгоритм построения кривых Безье с заданными контрольными точками
 */
public class BezierCurve {
    private List<Point> controlPoints;
    
    /**
     * Конструктор для создания кривой Безье
     * @param controlPoints список контрольных точек
     */
    public BezierCurve(List<Point> controlPoints) {
        this.controlPoints = new ArrayList<>(controlPoints);
    }
    
    /**
     * Конструктор для создания пустой кривой Безье
     */
    public BezierCurve() {
        this.controlPoints = new ArrayList<>();
    }
    
    /**
     * Добавить контрольную точку
     * @param point новая контрольная точка
     */
    public void addControlPoint(Point point) {
        controlPoints.add(point);
    }
    
    /**
     * Добавить контрольную точку по координатам
     * @param x координата X
     * @param y координата Y
     */
    public void addControlPoint(double x, double y) {
        controlPoints.add(new Point(x, y));
    }
    
    /**
     * Удалить контрольную точку по индексу
     * @param index индекс точки для удаления
     */
    public void removeControlPoint(int index) {
        if (index >= 0 && index < controlPoints.size()) {
            controlPoints.remove(index);
        }
    }
    
    /**
     * Получить контрольную точку по индексу
     * @param index индекс точки
     * @return контрольная точка
     */
    public Point getControlPoint(int index) {
        if (index >= 0 && index < controlPoints.size()) {
            return controlPoints.get(index);
        }
        return null;
    }
    
    /**
     * Получить количество контрольных точек
     * @return количество точек
     */
    public int getControlPointCount() {
        return controlPoints.size();
    }
    
    /**
     * Получить все контрольные точки
     * @return список контрольных точек
     */
    public List<Point> getControlPoints() {
        return new ArrayList<>(controlPoints);
    }
    
    /**
     * Вычислить точку на кривой Безье для заданного параметра t
     * @param t параметр от 0.0 до 1.0 (0 - начало кривой, 1 - конец)
     * @return точка на кривой
     */
    public Point getPoint(double t) {
        if (controlPoints.isEmpty()) {
            return new Point(0, 0);
        }
        
        if (controlPoints.size() == 1) {
            return new Point(controlPoints.get(0).getX(), controlPoints.get(0).getY());
        }
        
        // Ограничиваем параметр t в диапазоне [0, 1]
        t = Math.max(0.0, Math.min(1.0, t));
        
        int n = controlPoints.size() - 1; // степень кривой
        double x = 0.0;
        double y = 0.0;
        
        // Вычисляем точку по формуле кривой Безье
        for (int i = 0; i <= n; i++) {
            double binomialCoeff = binomialCoefficient(n, i);
            double term = binomialCoeff * Math.pow(1 - t, n - i) * Math.pow(t, i);
            
            Point controlPoint = controlPoints.get(i);
            x += term * controlPoint.getX();
            y += term * controlPoint.getY();
        }
        
        return new Point(x, y);
    }
    
    /**
     * Вычислить биномиальный коэффициент C(n, k)
     * @param n общее количество элементов
     * @param k количество выбираемых элементов
     * @return биномиальный коэффициент
     */
    private int binomialCoefficient(int n, int k) {
        if (k > n - k) {
            k = n - k; // используем симметрию
        }
        
        int result = 1;
        for (int i = 0; i < k; i++) {
            result = result * (n - i) / (i + 1);
        }
        
        return result;
    }
    
    /**
     * Генерировать точки для отрисовки кривой
     * @param segments количество сегментов для аппроксимации
     * @return список точек для отрисовки
     */
    public List<Point> generateCurvePoints(int segments) {
        List<Point> curvePoints = new ArrayList<>();
        
        for (int i = 0; i <= segments; i++) {
            double t = (double) i / segments;
            curvePoints.add(getPoint(t));
        }
        
        return curvePoints;
    }
    
    /**
     * Проверить, является ли кривая валидной (имеет достаточно точек)
     * @return true, если кривая валидна
     */
    public boolean isValid() {
        return controlPoints.size() >= 2;
    }
    
    /**
     * Очистить все контрольные точки
     */
    public void clear() {
        controlPoints.clear();
    }
    
    @Override
    public String toString() {
        return String.format("BezierCurve with %d control points", controlPoints.size());
    }
}
