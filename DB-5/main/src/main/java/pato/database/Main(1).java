package pato.database;

import pato.database.Database.Database;
import pato.database.ModelManagers.*;
import pato.database.Models.*;
import pato.database.Selects.SelectDatabase1;
import pato.database.Selects.SelectDatabase2;
import pato.database.Selects.SelectDatabase3;

import java.sql.*;
import java.util.*;

public class Main {
    public static boolean isTablesExists = true;

    public static void main(String[] args) throws ClassNotFoundException {
        Database db = new Database("org.postgresql.Driver",
                "jdbc:postgresql://localhost:5432/university_db",
                "postgres", "postgres");

        try {
            db.getCreateDeleteDatabase().createStructure(db);
        } catch (SQLException e) {
            System.out.println("Ошибка инициализации структуры БД: " + e.getMessage());
            return;
        }

        try (Scanner in = new Scanner(System.in)) {
            while (true) {
                try {
                    System.out.println("===== ГЛАВНОЕ МЕНЮ =====");
                    System.out.println("1. Создать структуру БД");
                    System.out.println("2. Удалить все таблицы");
                    System.out.println("3. Очистить и заполнить БД тестовыми данными");
                    System.out.println("4. Показать результаты всех SELECT-запросов");
                    System.out.println("5. Управление таблицами");
                    System.out.println("0. Выход");
                    System.out.print("Выберите пункт: ");

                    int choice = readInt(in);

                    if ((choice != 1 && choice != 0) && !isTablesExists) {
                        throw new IllegalArgumentException("Для начала создайте структуру БД!");
                    }

                    switch (choice) {
                        case 1 -> createStructure(db);
                        case 2 -> dropAll(db, in);
                        case 3 -> fillDB(db, in);
                        case 4 -> showAllSelects(db);
                        case 5 -> tablesMenu(db, in);
                        case 0 -> {
                            return;
                        }
                        default -> throw new IllegalArgumentException("Выберите число от 0 до 5!");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Ошибка ввода: " + e.getMessage());
                } catch (SQLException e) {
                    System.out.println("Ошибка работы с БД: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Непредвиденная ошибка: " + e.getMessage());
                }
            }
        }
    }

    private static void createStructure(Database db) {
        try {
            db.getCreateDeleteDatabase().createStructure(db);
            System.out.println("Структура БД создана");
            isTablesExists = true;
        } catch (SQLException e) {
            System.out.println("Ошибка работы с БД: " + e.getMessage());
        }
    }

    private static void dropAll(Database db, Scanner in) {
        try {
            System.out.println("Вы точно хотите удалить все таблицы?(да/нет)");
            if (readConfirm(in)) {
                db.getCreateDeleteDatabase().dropAll(db);
                System.out.println("Все таблицы удалены");
                isTablesExists = false;
            } else {
                System.out.println("Операция отменена!");
            }
        } catch (SQLException e) {
            System.out.println("Ошибка работы с БД: " + e.getMessage());
        }
    }

    private static void fillDB(Database db, Scanner in) {
        try {
            System.out.println("Вы точно хотите перезаписать все данные?(да/нет)");
            if (readConfirm(in)) {
                db.getCreateDeleteDatabase().dropAll(db);
                db.getCreateDeleteDatabase().createStructure(db);
                db.getFillDatabase().fillDB(db);
                System.out.println("БД очищена и заполнена тестовыми данными.");
                isTablesExists = true;
            } else {
                System.out.println("Операция отменена!");
            }
        } catch (SQLException e) {
            System.out.println("Ошибка работы с БД: " + e.getMessage());
        }
    }

    private static void showAllSelects(Database db) throws SQLException {
        SelectDatabase1 s1 = db.getSelectManagers().getSelectDatabase1();
        SelectDatabase2 s2 = db.getSelectManagers().getSelectDatabase2();
        SelectDatabase3 s3 = db.getSelectManagers().getSelectDatabase3();

        System.out.println("\n--- 1 задание 4 лабы ---");
        PrintTable.printTableWithModels(db.getTableManagers().getAppointmentsManager().readAll(db));
        PrintTable.printTableWithModels(List.of(db.getTableManagers().getAppointmentsManager().readByIds(1, 1, db)));

        PrintTable.printTableWithModels(db.getTableManagers().getChairsManager().readAll(db));
        PrintTable.printTableWithModels(List.of(db.getTableManagers().getChairsManager().readById(1, db)));

        PrintTable.printTableWithModels(db.getTableManagers().getGroupsManager().readAll(db));
        PrintTable.printTableWithModels(List.of(db.getTableManagers().getGroupsManager().readById(1, db)));

        PrintTable.printTableWithModels(db.getTableManagers().getPhonesManager().readAll(db));
        PrintTable.printTableWithModels(db.getTableManagers().getPhonesManager().readByTeacherId(1, db));

        PrintTable.printTableWithModels(db.getTableManagers().getRolesManager().readAll(db));
        PrintTable.printTableWithModels(List.of(db.getTableManagers().getRolesManager().readById(1, db)));

        PrintTable.printTableWithModels(db.getTableManagers().getSpecializationsManager().readAll(db));
        PrintTable.printTableWithModels(List.of(db.getTableManagers().getSpecializationsManager().readById(1, db)));

        PrintTable.printTableWithModels(db.getTableManagers().getTeachersManager().readAll(db));
        PrintTable.printTableWithModels(List.of(db.getTableManagers().getTeachersManager().readById(1, db)));

        PrintTable.printTableWithModels(db.getTableManagers().getUsersManager().readAll(db));
        PrintTable.printTableWithModels(List.of(db.getTableManagers().getUsersManager().readById(1, db)));

        System.out.println("\n--- 2 задание 4 лабы ---");
        PrintTable.printTable(s1.select1(1, db));
        PrintTable.printTable(s1.select2(1, db));
        PrintTable.printTable(s1.select3(1, db));
        PrintTable.printTable(s1.select4(1, db));
        PrintTable.printTable(s1.select5(db));

        System.out.println("\n--- 3 задание 4 лабы ---");
        PrintTable.printTable(s2.select1(db));
        PrintTable.printTable(s2.select2(db));
        PrintTable.printTable(s2.select3(db));

        System.out.println("\n--- 4 задание 4 лабы ---");
        PrintTable.printTable(s3.select1(db));
        PrintTable.printTable(s3.select2(db));
        PrintTable.printTable(s3.select3(db));
    }

    private static void tablesMenu(Database db, Scanner in) throws Exception {
        while (true) {
            System.out.println("\n===== МЕНЮ ТАБЛИЦ =====");
            System.out.println("1. roles");
            System.out.println("2. teachers");
            System.out.println("3. chairs");
            System.out.println("4. specializations");
            System.out.println("5. groups");
            System.out.println("6. users");
            System.out.println("7. phones");
            System.out.println("8. appointments");
            System.out.println("0. Назад");
            System.out.print("Выберите таблицу: ");

            int choice = readInt(in);

            switch (choice) {
                case 1 -> rolesManage(db, in);
                case 2 -> teachersManage(db, in);
                case 3 -> chairsManage(db, in);
                case 4 -> specsManage(db, in);
                case 5 -> groupsManage(db, in);
                case 6 -> usersManage(db, in);
                case 7 -> phonesManage(db, in);
                case 8 -> appointmentsManage(db, in);
                case 0 -> {
                    return;
                }
                default -> System.out.println("Неверный пункт");
            }
        }
    }

    private static void rolesManage(Database db, Scanner in) {
        RolesManager m = db.getTableManagers().getRolesManager();
        while (true) {
            try {
                System.out.println("\n--- ТАБЛИЦА: ROLES ---");
                System.out.println("1. Показать все");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Действие: ");
                int choice = readInt(in);
                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));
                    case 2 -> {
                        System.out.print("Название роли: ");
                        m.addRecord(new Role(in.nextLine().trim()), db);
                    }
                    case 3 -> {
                        System.out.print("ID: ");
                        int id = readInt(in);
                        System.out.print("Новое название: ");
                        m.updateRecord(new Role(id, in.nextLine().trim()), db);
                    }
                    case 4 -> {
                        System.out.print("ID для удаления: ");
                        m.removeById(readInt(in), db);
                    }
                    case 0 -> {
                        return;
                    }
                }
            } catch (SQLException e) {
                System.out.println("Ошибка БД: " + e.getMessage());
            }
        }
    }

    private static void teachersManage(Database db, Scanner in) {
        TeachersManager m = db.getTableManagers().getTeachersManager();
        while (true) {
            try {
                System.out.println("\n--- ТАБЛИЦА: TEACHERS ---");
                System.out.println("1. Показать всех");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Действие: ");
                int choice = readInt(in);
                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));
                    case 2 -> {
                        System.out.print("Фамилия: ");
                        String last = in.nextLine().trim();
                        System.out.print("Имя: ");
                        String first = in.nextLine().trim();
                        System.out.print("Отчество: ");
                        String middle = in.nextLine().trim();
                        System.out.print("Степень: ");
                        String degree = in.nextLine().trim();
                        System.out.print("Звание: ");
                        String rank = in.nextLine().trim();
                        m.addRecord(new Teacher(last, first, middle, degree.isEmpty() ? null : degree,
                                rank.isEmpty() ? null : rank), db);
                    }
                    case 3 -> {
                        System.out.print("ID: ");
                        int id = readInt(in);
                        System.out.print("Новая фамилия: ");
                        String last = in.nextLine().trim();
                        m.updateRecord(new Teacher(id, last, "First", "Middle", null, null), db);
                    }
                    case 4 -> {
                        System.out.print("ID для удаления: ");
                        m.removeById(readInt(in), db);
                    }
                    case 0 -> {
                        return;
                    }
                }
            } catch (SQLException e) {
                System.out.println("Ошибка БД: " + e.getMessage());
            }
        }
    }

    private static void chairsManage(Database db, Scanner in) {
        ChairsManager m = db.getTableManagers().getChairsManager();
        while (true) {
            try {
                System.out.println("\n--- ТАБЛИЦА: CHAIRS ---");
                System.out.println("1. Показать все");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Действие: ");
                int choice = readInt(in);
                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));
                    case 2 -> {
                        System.out.print("Название: ");
                        String name = in.nextLine().trim();
                        System.out.print("Кабинет: ");
                        m.addRecord(new Chair(name, readInt(in)), db);
                    }
                    case 3 -> {
                        System.out.print("ID: ");
                        int id = readInt(in);
                        System.out.print("Название: ");
                        String name = in.nextLine().trim();
                        System.out.print("Кабинет: ");
                        m.updateRecord(new Chair(id, name, readInt(in)), db);
                    }
                    case 4 -> {
                        System.out.print("ID для удаления: ");
                        m.removeById(readInt(in), db);
                    }
                    case 0 -> {
                        return;
                    }
                }
            } catch (SQLException e) {
                System.out.println("Ошибка БД: " + e.getMessage());
            }
        }
    }

    private static void specsManage(Database db, Scanner in) {
        SpecializationsManager m = db.getTableManagers().getSpecializationsManager();

        while (true) {
            try {
                System.out.println("\n--- ТАБЛИЦА: SPECIALIZATIONS ---");
                System.out.println("1. Показать все");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");

                System.out.print("Действие: ");
                int choice = readInt(in);
                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));
                    case 2 -> {

                        System.out.print("Код: ");
                        String code = in.nextLine().trim();

                        System.out.print("Название: ");
                        String name = in.nextLine().trim();

                        System.out.print("ID кафедры: ");
                        int chairId = readInt(in);

                        m.addRecord(new Specialization(code, name, chairId), db);
                    }
                    case 3 -> {

                        System.out.print("ID: ");
                        int id = readInt(in);

                        System.out.print("Новый код: ");
                        String code = in.nextLine().trim();

                        System.out.print("Новое название: ");
                        String name = in.nextLine().trim();

                        System.out.print("Новый ID кафедры: ");
                        int chairId = readInt(in);

                        m.updateRecord(
                                new Specialization(id, code, name, chairId),
                                db);
                    }
                    case 4 -> {

                        System.out.print("ID для удаления: ");

                        m.removeById(readInt(in), db);
                    }
                    case 0 -> {
                        return;
                    }
                }

            } catch (SQLException e) {

                System.out.println("Ошибка БД: " + e.getMessage());
            }
        }
    }

    private static void groupsManage(Database db, Scanner in) {
        GroupsManager m = db.getTableManagers().getGroupsManager();

        while (true) {
            try {
                System.out.println("\n--- ТАБЛИЦА: GROUPS ---");
                System.out.println("1. Показать все");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Действие: ");
                int choice = readInt(in);
                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));
                    case 2 -> {
                        System.out.print("Номер: ");
                        String num = in.nextLine().trim();

                        System.out.print("Форма: ");
                        String form = in.nextLine().trim();

                        System.out.print("Год: ");
                        int year = readInt(in);

                        System.out.print("ID спец: ");
                        int specId = readInt(in);

                        m.addRecord(new Group(num, form, year, specId), db);
                    }

                    case 3 -> {
                        System.out.print("ID: ");
                        int id = readInt(in);
                        System.out.print("Новый номер: ");
                        String num = in.nextLine().trim();
                        System.out.print("Новая форма: ");
                        String form = in.nextLine().trim();
                        System.out.print("Новый год: ");
                        int year = readInt(in);
                        System.out.print("Новый ID спец: ");
                        int specId = readInt(in);
                        m.updateRecord(new Group(id, num, form, year, specId), db);
                    }

                    case 4 -> {
                        System.out.print("ID для удаления: ");
                        m.removeById(readInt(in), db);
                    }

                    case 0 -> {
                        return;
                    }
                }

            } catch (SQLException e) {
                System.out.println("Ошибка БД: " + e.getMessage());
            }
        }
    }

    private static void usersManage(Database db, Scanner in) {
        UsersManager m = db.getTableManagers().getUsersManager();

        while (true) {
            try {
                System.out.println("\n--- ТАБЛИЦА: USERS ---");
                System.out.println("1. Показать всех");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Действие: ");
                int choice = readInt(in);
                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));
                    case 2 -> {
                        System.out.print("Логин: ");
                        String login = in.nextLine().trim();

                        System.out.print("Пароль: ");
                        String pass = in.nextLine().trim();

                        System.out.print("ID роли: ");
                        int roleId = readInt(in);

                        System.out.print("ID преподавателя: ");
                        int teacherId = readInt(in);

                        m.addRecord(new User(login, pass, roleId, teacherId), db);
                    }

                    case 3 -> {
                        System.out.print("ID: ");
                        int id = readInt(in);
                        System.out.print("Новый логин: ");
                        String login = in.nextLine().trim();
                        System.out.print("Новый пароль: ");
                        String pass = in.nextLine().trim();
                        System.out.print("Новый ID роли: ");
                        int roleId = readInt(in);
                        System.out.print("Новый ID преподавателя: ");
                        int teacherId = readInt(in);

                        m.updateRecord(new User(id, login, pass, roleId, teacherId), db);
                    }

                    case 4 -> {
                        System.out.print("ID для удаления: ");
                        m.removeById(readInt(in), db);
                    }

                    case 0 -> {
                        return;
                    }
                }

            } catch (SQLException e) {
                System.out.println("Ошибка БД: " + e.getMessage());
            }
        }
    }

    private static void phonesManage(Database db, Scanner in) {
        PhonesManager m = db.getTableManagers().getPhonesManager();

        while (true) {
            try {
                System.out.println("\n--- ТАБЛИЦА: PHONES ---");
                System.out.println("1. Показать все");
                System.out.println("2. Добавить");
                System.out.println("3. Удалить по ID преп.");
                System.out.println("0. Назад");
                System.out.print("Действие: ");
                int choice = readInt(in);
                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));
                    case 2 -> {
                        System.out.print("ID преподавателя: ");
                        int tId = readInt(in);
                        System.out.print("Телефон: ");
                        String phone = in.nextLine().trim();
                        m.addRecord(new Phone(tId, phone), db);
                    }
                    case 3 -> {
                        System.out.print("ID преподавателя для удаления: ");
                        m.removeByTeacherId(readInt(in), db);
                    }
                    case 0 -> {
                        return;
                    }
                }

            } catch (SQLException e) {
                System.out.println("Ошибка БД: " + e.getMessage());
            }
        }
    }

    private static void appointmentsManage(Database db, Scanner in) {
        AppointmentsManager m = db.getTableManagers().getAppointmentsManager();

        while (true) {
            try {
                System.out.println("\n--- ТАБЛИЦА: APPOINTMENTS ---");
                System.out.println("1. Показать все");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Действие: ");
                int choice = readInt(in);
                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));
                    case 2 -> {
                        System.out.print("ID кафедры: ");
                        int cId = readInt(in);
                        System.out.print("ID преп: ");
                        int tId = readInt(in);
                        System.out.print("Должность: ");
                        String post = in.nextLine().trim();
                        System.out.print("Ставка: ");
                        float rate = readFloat(in);
                        m.addRecord(new Appointment(cId, tId, post, rate), db);
                    }
                    case 3 -> {
                        System.out.print("ID кафедры: ");
                        int cId = readInt(in);
                        System.out.print("ID преподавателя: ");
                        int tId = readInt(in);
                        System.out.print("Новая должность: ");
                        String post = in.nextLine().trim();
                        System.out.print("Новая ставка: ");
                        float rate = readFloat(in);
                        m.updateRecord(new Appointment(cId, tId, post, rate), db);
                    }
                    case 4 -> {
                        System.out.print("ID кафедры: ");
                        int cId = readInt(in);
                        System.out.print("ID преподавателя: ");
                        m.removeByIds(cId, readInt(in), db);
                    }
                    case 0 -> {
                        return;
                    }
                }
            } catch (SQLException e) {
                System.out.println("Ошибка БД: " + e.getMessage());
            }
        }
    }

    private static boolean readConfirm(Scanner in) {
        String line = in.nextLine().strip().toLowerCase();
        return line.equals("да") || line.equals("y");
    }

    private static int readInt(Scanner in) {
        while (true) {
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Введите целое число: ");
            }
        }
    }

    private static float readFloat(Scanner in) {
        while (true) {
            try {
                return Float.parseFloat(in.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Введите число (например, 1.5): ");
            }
        }
    }

    public static <T> List<T> singleOrEmpty(T obj) {
        return obj == null ? List.of() : List.of(obj);
    }
}