/**
 * Перечисление режимов отображения цвета для кривых Безье
 */
public enum ColorMode {
    NORMAL("Обычный"),
    RAINBOW("Радуга"),
    WARM("Теплый"),
    COOL("Холодный");
    
    private final String displayName;
    
    /**
     * Конструктор режима цвета
     * @param displayName отображаемое имя
     */
    ColorMode(String displayName) {
        this.displayName = displayName;
    }
    
    /**
     * Получить отображаемое имя
     * @return имя для отображения в UI
     */
    public String getDisplayName() {
        return displayName;
    }
    
    /**
     * Получить режим по отображаемому имени
     * @param displayName имя для поиска
     * @return режим цвета или NORMAL по умолчанию
     */
    public static ColorMode fromDisplayName(String displayName) {
        for (ColorMode mode : values()) {
            if (mode.displayName.equals(displayName)) {
                return mode;
            }
        }
        return NORMAL;
    }
}
