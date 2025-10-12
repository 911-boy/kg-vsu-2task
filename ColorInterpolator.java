import java.awt.Color;

// Класс для интерполяции цвета между двумя цветами
public class ColorInterpolator {
    
    public static Color interpolate(Color color1, Color color2, double t) {
        t = Math.max(0.0, Math.min(1.0, t));
        
        int r1 = color1.getRed();
        int g1 = color1.getGreen();
        int b1 = color1.getBlue();
        int a1 = color1.getAlpha();
        
        int r2 = color2.getRed();
        int g2 = color2.getGreen();
        int b2 = color2.getBlue();
        int a2 = color2.getAlpha();
        
        int r = (int) (r1 + (r2 - r1) * t);
        int g = (int) (g1 + (g2 - g1) * t);
        int b = (int) (b1 + (b2 - b1) * t);
        int a = (int) (a1 + (a2 - a1) * t);
        
        return new Color(r, g, b, a);
    }
    
    public static Color interpolateRGB(int r1, int g1, int b1, int r2, int g2, int b2, double t) {
        t = Math.max(0.0, Math.min(1.0, t));
        
        int r = (int) (r1 + (r2 - r1) * t);
        int g = (int) (g1 + (g2 - g1) * t);
        int b = (int) (b1 + (b2 - b1) * t);
        
        return new Color(r, g, b);
    }
    
    public static Color gradient(Color[] colors, double t) {
        if (colors.length == 0) {
            return Color.BLACK;
        }
        
        if (colors.length == 1) {
            return colors[0];
        }
        
        t = Math.max(0.0, Math.min(1.0, t));
        
        double scaledT = t * (colors.length - 1);
        int index1 = (int) Math.floor(scaledT);
        int index2 = Math.min(index1 + 1, colors.length - 1);
        
        double localT = scaledT - index1;
        
        return interpolate(colors[index1], colors[index2], localT);
    }
    
    public static Color rainbow(double t) {
        t = Math.max(0.0, Math.min(1.0, t));
        
        Color[] rainbowColors = {
            Color.RED,
            Color.ORANGE,
            Color.YELLOW,
            Color.GREEN,
            Color.CYAN,
            Color.BLUE,
            Color.MAGENTA
        };
        
        return gradient(rainbowColors, t);
    }
    
    public static Color warm(double t) {
        return interpolate(Color.RED, Color.YELLOW, t);
    }
    
    public static Color cool(double t) {
        return interpolate(Color.BLUE, Color.GREEN, t);
    }
}
