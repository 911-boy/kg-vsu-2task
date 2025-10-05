/**
 * Класс для представления точки в двумерном пространстве
 * Используется как контрольная точка для кривых Безье
 */
public class Point {
    private double x;
    private double y;
    
    /**
     * Конструктор точки с заданными координатами
     * @param x координата по оси X
     * @param y координата по оси Y
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Получить координату X
     * @return координата X
     */
    public double getX() {
        return x;
    }
    
    /**
     * Получить координату Y
     * @return координата Y
     */
    public double getY() {
        return y;
    }
    
    /**
     * Установить координату X
     * @param x новая координата X
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Установить координату Y
     * @param y новая координата Y
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Установить новые координаты точки
     * @param x новая координата X
     * @param y новая координата Y
     */
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Вычислить расстояние до другой точки
     * @param other другая точка
     * @return расстояние между точками
     */
    public double distanceTo(Point other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    /**
     * Проверить, находится ли точка в заданном радиусе от текущей
     * @param other другая точка
     * @param radius радиус
     * @return true, если точка в радиусе
     */
    public boolean isNear(Point other, double radius) {
        return distanceTo(other) <= radius;
    }
    
    @Override
    public String toString() {
        return String.format("Point(%.2f, %.2f)", x, y);
    }
}
