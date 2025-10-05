import java.awt.Color;

/**
 * Контроллер для управления кривыми Безье
 * Отделяет логику приложения от представления
 */
public class BezierController {
    private BezierCurve bezierCurve;
    private ColorMode colorMode;
    
    /**
     * Конструктор контроллера
     */
    public BezierController() {
        this.bezierCurve = new BezierCurve();
        this.colorMode = ColorMode.NORMAL;
    }
    
    /**
     * Получить текущую кривую Безье
     * @return кривая Безье
     */
    public BezierCurve getBezierCurve() {
        return bezierCurve;
    }
    
    /**
     * Добавить контрольную точку
     * @param x координата X
     * @param y координата Y
     */
    public void addControlPoint(double x, double y) {
        bezierCurve.addControlPoint(x, y);
    }
    
    /**
     * Обновить позицию контрольной точки
     * @param index индекс точки
     * @param x новая координата X
     * @param y новая координата Y
     */
    public void updateControlPoint(int index, double x, double y) {
        Point point = bezierCurve.getControlPoint(index);
        if (point != null) {
            point.setPosition(x, y);
        }
    }
    
    /**
     * Найти индекс контрольной точки в заданной позиции
     * @param x координата X
     * @param y координата Y
     * @param radius радиус поиска
     * @return индекс точки или -1, если не найдена
     */
    public int findControlPointAt(double x, double y, double radius) {
        Point searchPoint = new Point(x, y);
        for (int i = 0; i < bezierCurve.getControlPointCount(); i++) {
            Point controlPoint = bezierCurve.getControlPoint(i);
            if (controlPoint.isNear(searchPoint, radius)) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Очистить все контрольные точки
     */
    public void clear() {
        bezierCurve.clear();
    }
    
    /**
     * Создать демонстрационную кривую
     */
    public void createDemoCurve() {
        clear();
        bezierCurve.addControlPoint(100, 400);
        bezierCurve.addControlPoint(200, 200);
        bezierCurve.addControlPoint(400, 150);
        bezierCurve.addControlPoint(600, 300);
        bezierCurve.addControlPoint(700, 450);
    }
    
    /**
     * Установить режим цвета
     * @param colorMode новый режим цвета
     */
    public void setColorMode(ColorMode colorMode) {
        this.colorMode = colorMode;
    }
    
    /**
     * Получить текущий режим цвета
     * @return режим цвета
     */
    public ColorMode getColorMode() {
        return colorMode;
    }
    
    /**
     * Получить цвет для заданного параметра t
     * @param t параметр от 0.0 до 1.0
     * @return цвет для отрисовки
     */
    public Color getColorForParameter(double t) {
        switch (colorMode) {
            case RAINBOW:
                return ColorInterpolator.rainbow(t);
            case WARM:
                return ColorInterpolator.warm(t);
            case COOL:
                return ColorInterpolator.cool(t);
            case NORMAL:
            default:
                return ColorInterpolator.interpolate(Color.BLUE, Color.RED, t);
        }
    }
}
