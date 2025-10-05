/**
 * Тестовый класс для проверки функциональности кривых Безье
 * Демонстрирует различные сценарии использования
 */
public class BezierTest {
    
    /**
     * Тест базовой функциональности кривой Безье
     */
    public static void testBasicFunctionality() {
        System.out.println("=== Тест базовой функциональности ===");
        
        BezierCurve curve = new BezierCurve();
        
        // Добавляем контрольные точки
        curve.addControlPoint(0, 0);
        curve.addControlPoint(100, 100);
        curve.addControlPoint(200, 50);
        
        System.out.println("Количество контрольных точек: " + curve.getControlPointCount());
        System.out.println("Кривая валидна: " + curve.isValid());
        
        // Тестируем вычисление точек на кривой
        Point startPoint = curve.getPoint(0.0);
        Point endPoint = curve.getPoint(1.0);
        Point midPoint = curve.getPoint(0.5);
        
        System.out.println("Начальная точка: " + startPoint);
        System.out.println("Конечная точка: " + endPoint);
        System.out.println("Средняя точка: " + midPoint);
        
        System.out.println();
    }
    
    /**
     * Тест интерполяции цвета
     */
    public static void testColorInterpolation() {
        System.out.println("=== Тест интерполяции цвета ===");
        
        // Тест базовой интерполяции
        java.awt.Color red = java.awt.Color.RED;
        java.awt.Color blue = java.awt.Color.BLUE;
        
        java.awt.Color midColor = ColorInterpolator.interpolate(red, blue, 0.5);
        System.out.println("Средний цвет между красным и синим: " + midColor);
        
        // Тест радужного градиента
        java.awt.Color rainbowStart = ColorInterpolator.rainbow(0.0);
        java.awt.Color rainbowEnd = ColorInterpolator.rainbow(1.0);
        System.out.println("Начало радуги: " + rainbowStart);
        System.out.println("Конец радуги: " + rainbowEnd);
        
        System.out.println();
    }
    
    /**
     * Тест различных конфигураций кривых
     */
    public static void testDifferentCurves() {
        System.out.println("=== Тест различных конфигураций кривых ===");
        
        // Кривая с 2 точками (линейная)
        BezierCurve linearCurve = new BezierCurve();
        linearCurve.addControlPoint(0, 0);
        linearCurve.addControlPoint(100, 100);
        System.out.println("Линейная кривая (2 точки): " + linearCurve.isValid());
        
        // Кривая с 3 точками (квадратичная)
        BezierCurve quadraticCurve = new BezierCurve();
        quadraticCurve.addControlPoint(0, 0);
        quadraticCurve.addControlPoint(50, 100);
        quadraticCurve.addControlPoint(100, 0);
        System.out.println("Квадратичная кривая (3 точки): " + quadraticCurve.isValid());
        
        // Кривая с 4 точками (кубическая)
        BezierCurve cubicCurve = new BezierCurve();
        cubicCurve.addControlPoint(0, 0);
        cubicCurve.addControlPoint(33, 100);
        cubicCurve.addControlPoint(66, -50);
        cubicCurve.addControlPoint(100, 50);
        System.out.println("Кубическая кривая (4 точки): " + cubicCurve.isValid());
        
        // Пустая кривая
        BezierCurve emptyCurve = new BezierCurve();
        System.out.println("Пустая кривая: " + emptyCurve.isValid());
        
        System.out.println();
    }
    
    /**
     * Тест производительности
     */
    public static void testPerformance() {
        System.out.println("=== Тест производительности ===");
        
        BezierCurve curve = new BezierCurve();
        curve.addControlPoint(0, 0);
        curve.addControlPoint(100, 100);
        curve.addControlPoint(200, 50);
        curve.addControlPoint(300, 150);
        
        int iterations = 10000;
        long startTime = System.currentTimeMillis();
        
        // Генерируем много точек на кривой
        for (int i = 0; i < iterations; i++) {
            double t = (double) i / iterations;
            curve.getPoint(t);
        }
        
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        
        System.out.println("Время генерации " + iterations + " точек: " + duration + " мс");
        System.out.println("Среднее время на точку: " + (double) duration / iterations + " мс");
        
        System.out.println();
    }
    
    /**
     * Главный метод для запуска всех тестов
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        System.out.println("Запуск тестов кривых Безье...\n");
        
        testBasicFunctionality();
        testColorInterpolation();
        testDifferentCurves();
        testPerformance();
        
        System.out.println("Все тесты завершены!");
    }
}
