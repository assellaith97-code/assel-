@DeprecatedEx(message = "Используйте класс NewUserService вместо этого")
class OldUserService {

    @DeprecatedEx(message = "Используйте метод findUserById() вместо этого")
    void getUser(String id) {
        System.out.println("Получение пользователя: " + id);
    }

    void createUser(String name) {
        System.out.println("Создание пользователя: " + name);
    }

    @DeprecatedEx(message = "Используйте метод deleteUserById() вместо этого")
    void removeUser(String id) {
        System.out.println("Удаление пользователя: " + id);
    }
}