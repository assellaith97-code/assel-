import java.lang.annotation.*;

// Аннотация может применяться к классам и методам
@Target({ElementType.TYPE, ElementType.METHOD})
// Аннотация сохраняется во время выполнения (для рефлексии)
@Retention(RetentionPolicy.RUNTIME)
// Документирование аннотации
@Documented
@interface DeprecatedEx {
    // Параметр с альтернативой
    String message();
}