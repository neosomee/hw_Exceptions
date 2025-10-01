public class Main {
    public static void main(String[] args) {
        try {
            UserValidation.validateCredentials("java_skypro_go", "D_1hWiKjjP_9", "D_1hWiKjjP_9");
            System.out.println("Доступ разрешен, Джузо Сузуя.");
        } catch (WrongLoginException | WrongPasswordException e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.out.println("Доступ запрещен, ты не Джузо Сузуя ");
        }
    }
}