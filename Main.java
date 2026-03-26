public class Main {
    public static void main(String[] args) {
        System.out.println("=== ПРОВЕРКА АННОТАЦИЙ @DeprecatedEx ===\n");

        System.out.println("--- Проверка OldUserService ---");
        AnnotationHandler.checkClass(OldUserService.class);

        System.out.println("\n--- Проверка NewUserService ---");
        AnnotationHandler.checkClass(NewUserService.class);
    }
}