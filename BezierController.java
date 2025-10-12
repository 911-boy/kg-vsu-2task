import java.awt.Color;

// Контроллер для управления кривыми Безье
public class BezierController {
    private BezierCurve bezierCurve;
    private ColorMode colorMode;
    
    public BezierController() {
        this.bezierCurve = new BezierCurve();
        this.colorMode = ColorMode.NORMAL;
    }
    
    public BezierCurve getBezierCurve() {
        return bezierCurve;
    }
    
    public void addControlPoint(double x, double y) {
        bezierCurve.addControlPoint(x, y);
    }
    
    public void updateControlPoint(int index, double x, double y) {
        Point point = bezierCurve.getControlPoint(index);
        if (point != null) {
            point.setPosition(x, y);
        }
    }
    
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
    
    public void clear() {
        bezierCurve.clear();
    }
    
    public void createDemoCurve() {
        clear();
        bezierCurve.addControlPoint(100, 400);
        bezierCurve.addControlPoint(200, 200);
        bezierCurve.addControlPoint(400, 150);
        bezierCurve.addControlPoint(600, 300);
        bezierCurve.addControlPoint(700, 450);
    }
    
    public void setColorMode(ColorMode colorMode) {
        this.colorMode = colorMode;
    }
    
    public ColorMode getColorMode() {
        return colorMode;
    }
    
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
