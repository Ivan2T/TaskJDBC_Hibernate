package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;


public class Main {
    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");
        
        UserService userService = new UserServiceImpl();

        try {
            System.out.println("=== ШАГ 1: Создание таблицы ===");
            userService.createUsersTable();

            System.out.println("\n=== ШАГ 2: Добавление пользователей ===");
            userService.saveUser("Дима", "Иванов", (byte) 25);
            userService.saveUser("Петр", "Петров", (byte) 30);
            userService.saveUser("Мария", "Смирнова", (byte) 22);
            userService.saveUser("Анна", "Сидорова", (byte) 28);

            System.out.println("\n=== ШАГ 3: Получение списка пользователей ===");
            java.util.List<User> users = userService.getAllUsers();

            if (users == null) {
                System.out.println("Метод getAllUsers вернул NULL!");
            } else if (users.isEmpty()) {
                System.out.println("Список получен, но он ПУСТОЙ.");
            } else {
                for (User user : users) {
                    System.out.println(user);
                }
            }

            // System.out.println("\n=== ШАГ 4: Очистка таблицы ===");
            // userService.cleanUsersTable();

            // System.out.println("\n=== ШАГ 5: Удаление таблицы ===");
            // userService.dropUsersTable();

        } catch (Exception e) {
            System.err.println("!!! ПРОГРАММА ОСТАНОВЛЕНА ИЗ-ЗА ОШИБКИ !!!");
            e.printStackTrace();
         
        }
    }
}