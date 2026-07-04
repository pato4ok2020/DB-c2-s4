package pato.database;

import pato.database.Database.Database;
import pato.database.ModelManagers.AppointmentsManager;
import pato.database.ModelManagers.ChairsManager;
import pato.database.ModelManagers.GroupsManager;
import pato.database.ModelManagers.PhonesManager;
import pato.database.ModelManagers.RolesManager;
import pato.database.ModelManagers.SpecializationsManager;
import pato.database.ModelManagers.TeachersManager;
import pato.database.ModelManagers.UsersManager;
import pato.database.Models.Appointment;
import pato.database.Models.Chair;
import pato.database.Models.Group;
import pato.database.Models.Phone;
import pato.database.Models.Role;
import pato.database.Models.Specialization;
import pato.database.Models.Teacher;
import pato.database.Models.User;
import pato.database.Selects.SelectDatabase1;
import pato.database.Selects.SelectDatabase2;
import pato.database.Selects.SelectDatabase3;

import java.sql.*;
import java.util.*;

public class Main {
    public static boolean isTablesExists = true;

    public static void main(String[] args) throws Exception {

        Database db = new Database("org.postgresql.Driver",
                "jdbc:postgresql://localhost:5432/university_db",
                "postgres", "postgres");
        db.getCreateDeleteDatabase().createStructure(db);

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
                    System.out.println("Ошибка!");
                    System.out.println(e.getMessage());
                } catch (SQLException e) {
                    System.out.println("Произошла ошибка при выполнении запроса!");
                    e.printStackTrace();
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
            e.printStackTrace();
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
            e.printStackTrace();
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
            } else {
                System.out.println("Операция отменена!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void showAllSelects(Database db) throws SQLException {
        SelectDatabase1 s1 = db.getSelectManagers().getSelectDatabase1();
        SelectDatabase2 s2 = db.getSelectManagers().getSelectDatabase2();
        SelectDatabase3 s3 = db.getSelectManagers().getSelectDatabase3();

        System.out.println("1 задание 4 лабы");
        PrintTable.printTableWithModels(db.getTableManagers().getAppointmentsManager().readAll(db));
        PrintTable.printTableWithModels(
                singleOrEmpty(db.getTableManagers().getAppointmentsManager().readByIds(1, 1, db)));
        PrintTable.printTableWithModels(db.getTableManagers().getChairsManager().readAll(db));
        PrintTable.printTableWithModels(singleOrEmpty(db.getTableManagers().getChairsManager().readById(1, db)));
        PrintTable.printTableWithModels(db.getTableManagers().getGroupsManager().readAll(db));
        PrintTable.printTableWithModels(singleOrEmpty(db.getTableManagers().getGroupsManager().readById(1, db)));
        PrintTable.printTableWithModels(db.getTableManagers().getPhonesManager().readAll(db));
        PrintTable.printTableWithModels(db.getTableManagers().getPhonesManager().readByTeacherId(1, db));
        PrintTable.printTableWithModels(db.getTableManagers().getRolesManager().readAll(db));
        PrintTable.printTableWithModels(singleOrEmpty(db.getTableManagers().getRolesManager().readById(1, db)));
        PrintTable.printTableWithModels(db.getTableManagers().getSpecializationsManager().readAll(db));
        PrintTable.printTableWithModels(
                singleOrEmpty(db.getTableManagers().getSpecializationsManager().readById(1, db)));
        PrintTable.printTableWithModels(db.getTableManagers().getTeachersManager().readAll(db));
        PrintTable.printTableWithModels(singleOrEmpty(db.getTableManagers().getTeachersManager().readById(1, db)));
        PrintTable.printTableWithModels(db.getTableManagers().getUsersManager().readAll(db));
        PrintTable.printTableWithModels(singleOrEmpty(db.getTableManagers().getUsersManager().readById(1, db)));

        System.out.println("2 задание 4 лабы");
        System.out.println("1 часть");
        PrintTable.printTable(s1.select1(1, db));
        System.out.println("2 часть");
        PrintTable.printTable(s1.select2(1, db));
        System.out.println("3 часть");
        PrintTable.printTable(s1.select3(1, db));
        System.out.println("4 часть");
        PrintTable.printTable(s1.select4(1, db));
        System.out.println("5 часть");
        PrintTable.printTable(s1.select5(db));

        System.out.println("3 задание 4 лабы");
        System.out.println("1 часть");
        PrintTable.printTable(s2.select1(db));
        System.out.println("2 часть");
        PrintTable.printTable(s2.select2(db));
        System.out.println("3 часть");
        PrintTable.printTable(s2.select3(db));

        System.out.println("4 задание 4 лабы");
        System.out.println("1 часть");
        PrintTable.printTable(s3.select1(db));
        System.out.println("2 часть");
        PrintTable.printTable(s3.select2(db));
        System.out.println("3 часть");
        PrintTable.printTable(s3.select3(db));
    }

    private static void tablesMenu(Database db, Scanner in) throws Exception {
        while (true) {
            System.out.println("===== Меню таблиц =====");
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

    private static void rolesManage(Database db, Scanner in) throws Exception {
        RolesManager m = db.getTableManagers().getRolesManager();

        while (true) {
            try {
                System.out.println("--- Таблица roles ---");
                System.out.println("1. Показать все");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Выберите действие: ");

                int choice = readInt(in);

                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));

                    case 2 -> {
                        System.out.print("Название роли: ");
                        String name = in.nextLine().trim();
                        m.addRecord(new Role(name), db);
                    }

                    case 3 -> {
                        System.out.print("ID роли: ");
                        int id = readInt(in);
                        System.out.print("Новое название: ");
                        String name = in.nextLine().trim();
                        m.updateRecord(new Role(id, name), db);
                    }

                    case 4 -> {
                        System.out.print("ID роли: ");
                        int id = readInt(in);
                        m.removeById(id, db);
                    }

                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Неверный пункт");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка!");
                System.out.println(e.getMessage());
            }
        }
    }

    private static void teachersManage(Database db, Scanner in) throws Exception {
        TeachersManager m = db.getTableManagers().getTeachersManager();

        while (true) {
            try {
                System.out.println("--- Таблица teachers ---");
                System.out.println("1. Показать всех");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Выберите действие: ");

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
                        System.out.print("Степень (или пусто): ");
                        String degree = in.nextLine().trim();
                        System.out.print("Звание (или пусто): ");
                        String rank = in.nextLine().trim();

                        m.addRecord(new Teacher(last, first, middle,
                                degree.isEmpty() ? null : degree,
                                rank.isEmpty() ? null : rank), db);
                    }

                    case 3 -> {
                        System.out.print("ID преподавателя: ");
                        int id = readInt(in);
                        System.out.print("Фамилия: ");
                        String last = in.nextLine().trim();
                        System.out.print("Имя: ");
                        String first = in.nextLine().trim();
                        System.out.print("Отчество: ");
                        String middle = in.nextLine().trim();
                        System.out.print("Степень (или пусто): ");
                        String degree = in.nextLine().trim();
                        System.out.print("Звание (или пусто): ");
                        String rank = in.nextLine().trim();

                        m.updateRecord(new Teacher(id, last, first, middle, degree.isEmpty() ? null : degree,
                                rank.isEmpty() ? null : rank), db);
                    }

                    case 4 -> {
                        System.out.print("ID преподавателя: ");
                        int id = readInt(in);
                        m.removeById(id, db);
                    }

                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Неверный пункт");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка!");
                System.out.println(e.getMessage());
            }
        }
    }

    private static void chairsManage(Database db, Scanner in) throws Exception {
        ChairsManager m = db.getTableManagers().getChairsManager();

        while (true) {
            try {
                System.out.println("--- Таблица chairs ---");
                System.out.println("1. Показать все");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Выберите действие: ");

                int choice = readInt(in);

                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));

                    case 2 -> {
                        System.out.print("Название кафедры: ");
                        String name = in.nextLine().trim();
                        System.out.print("Номер кабинета: ");
                        int office = readInt(in);
                        m.addRecord(new Chair(name, office), db);
                    }

                    case 3 -> {
                        System.out.print("ID кафедры: ");
                        int id = readInt(in);
                        System.out.print("Новое название: ");
                        String name = in.nextLine().trim();
                        System.out.print("Новый кабинет: ");
                        int office = readInt(in);
                        m.updateRecord(new Chair(id, name, office), db);
                    }

                    case 4 -> {
                        System.out.print("ID кафедры: ");
                        int id = readInt(in);
                        m.removeById(id, db);
                    }

                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Неверный пункт");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка!");
                System.out.println(e.getMessage());
            }
        }
    }

    private static void specsManage(Database db, Scanner in) throws Exception {
        SpecializationsManager m = db.getTableManagers().getSpecializationsManager();

        while (true) {
            try {
                System.out.println("--- Таблица specializations ---");
                System.out.println("1. Показать все");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Выберите действие: ");

                int choice = readInt(in);

                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));

                    case 2 -> {
                        System.out.print("Код (12 символов): ");
                        String code = in.nextLine().trim();
                        System.out.print("Название: ");
                        String name = in.nextLine().trim();
                        System.out.print("ID кафедры: ");
                        int chairId = readInt(in);
                        m.addRecord(new Specialization(code, name, chairId), db);
                    }

                    case 3 -> {
                        System.out.print("ID специальности: ");
                        int id = readInt(in);
                        System.out.print("Код (12 символов): ");
                        String code = in.nextLine().trim();
                        System.out.print("Название: ");
                        String name = in.nextLine().trim();
                        System.out.print("ID кафедры: ");
                        int chairId = readInt(in);
                        m.updateRecord(new Specialization(id, code, name, chairId), db);
                    }

                    case 4 -> {
                        System.out.print("ID специальности: ");
                        m.removeById(readInt(in), db);
                    }

                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Неверный пункт");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка!");
                System.out.println(e.getMessage());
            }
        }
    }

    private static void groupsManage(Database db, Scanner in) throws Exception {
        GroupsManager m = db.getTableManagers().getGroupsManager();

        while (true) {
            try {
                System.out.println("--- Таблица groups ---");
                System.out.println("1. Показать все");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Выберите действие: ");

                int choice = readInt(in);

                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));

                    case 2 -> {
                        System.out.print("Номер группы: ");
                        String number = in.nextLine().trim();
                        System.out.print("Форма обучения (очная/заочная): ");
                        String form = in.nextLine().trim();
                        System.out.print("Год набора: ");
                        int year = readInt(in);
                        System.out.print("ID специальности: ");
                        int specId = readInt(in);
                        m.addRecord(new Group(number, form, year, specId), db);
                    }

                    case 3 -> {
                        System.out.print("ID группы: ");
                        int id = readInt(in);
                        System.out.print("Номер группы: ");
                        String number = in.nextLine().trim();
                        System.out.print("Форма обучения (очная/заочная): ");
                        String form = in.nextLine().trim();
                        System.out.print("Год набора: ");
                        int year = readInt(in);
                        System.out.print("ID специальности: ");
                        int specId = readInt(in);
                        m.updateRecord(new Group(id, number, form, year, specId), db);
                    }

                    case 4 -> {
                        System.out.print("ID группы: ");
                        m.removeById(readInt(in), db);
                    }

                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Неверный пункт");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка!");
                System.out.println(e.getMessage());
            }
        }
    }

    private static void usersManage(Database db, Scanner in) throws Exception {
        UsersManager m = db.getTableManagers().getUsersManager();

        while (true) {
            try {
                System.out.println("--- Таблица users ---");
                System.out.println("1. Показать всех");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Выберите действие: ");

                int choice = readInt(in);

                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));

                    case 2 -> {
                        System.out.print("Логин: ");
                        String login = in.nextLine().trim();
                        System.out.print("Пароль (мин. 4 символа): ");
                        String password = in.nextLine().trim();
                        System.out.print("ID роли: ");
                        int roleId = readInt(in);
                        System.out.print("ID преподавателя: ");
                        int teacherId = readInt(in);

                        m.addRecord(new User(login, password, roleId, teacherId), db);
                    }

                    case 3 -> {
                        System.out.print("ID пользователя: ");
                        int id = readInt(in);
                        System.out.print("Логин: ");
                        String login = in.nextLine().trim();
                        System.out.print("Пароль (мин. 4 символа): ");
                        String password = in.nextLine().trim();
                        System.out.print("ID роли: ");
                        int roleId = readInt(in);
                        System.out.print("ID преподавателя: ");
                        int teacherId = readInt(in);
                        m.updateRecord(new User(id, login, password, roleId, teacherId), db);
                    }

                    case 4 -> {
                        System.out.print("ID пользователя: ");
                        m.removeById(readInt(in), db);
                    }

                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Неверный пункт");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка!");
                System.out.println(e.getMessage());
            }
        }
    }

    private static void phonesManage(Database db, Scanner in) throws Exception {
        PhonesManager phonesManager = db.getTableManagers().getPhonesManager();

        while (true) {
            try {
                System.out.println("--- Таблица phones ---");
                System.out.println("1. Показать все");
                System.out.println("2. Добавить");
                System.out.println("3. Удалить по ID преподавателя");
                System.out.println("0. Назад");
                System.out.print("Выберите действие: ");

                int choice = readInt(in);

                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(phonesManager.readAll(db));

                    case 2 -> {
                        System.out.print("ID преподавателя: ");
                        int teacherId = readInt(in);
                        System.out.print("Телефон: ");
                        String phone = in.nextLine().trim();
                        phonesManager.addRecord(new Phone(teacherId, phone), db);
                    }

                    case 3 -> {
                        System.out.print("ID преподавателя: ");
                        phonesManager.removeByTeacherId(readInt(in), db);
                    }

                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Неверный пункт");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка!");
                System.out.println(e.getMessage());
            }
        }
    }

    private static void appointmentsManage(Database db, Scanner in) throws Exception {
        AppointmentsManager m = db.getTableManagers().getAppointmentsManager();

        while (true) {
            try {
                System.out.println("--- Таблица appointments ---");
                System.out.println("1. Показать все");
                System.out.println("2. Добавить");
                System.out.println("3. Изменить");
                System.out.println("4. Удалить");
                System.out.println("0. Назад");
                System.out.print("Выберите действие: ");

                int choice = readInt(in);

                switch (choice) {
                    case 1 -> PrintTable.printTableWithModels(m.readAll(db));

                    case 2 -> {
                        System.out.print("ID кафедры: ");
                        int chairId = readInt(in);
                        System.out.print("ID преподавателя: ");
                        int teacherId = readInt(in);
                        System.out.print("Должность: ");
                        String post = in.nextLine().trim();
                        System.out.print("Ставка (0 < rate <= 2): ");
                        float rate = readFloat(in);
                        m.addRecord(new Appointment(chairId, teacherId, post, rate), db);
                    }

                    case 3 -> {
                        System.out.print("ID кафедры: ");
                        int chairId = readInt(in);
                        System.out.print("ID преподавателя: ");
                        int teacherId = readInt(in);
                        System.out.print("Должность: ");
                        String post = in.nextLine().trim();
                        System.out.print("Ставка (0 < rate <= 2): ");
                        float rate = readFloat(in);
                        m.updateRecord(new Appointment(chairId, teacherId, post, rate), db);
                    }

                    case 4 -> {
                        System.out.print("ID кафедры: ");
                        int chairId = readInt(in);
                        System.out.print("ID преподавателя: ");
                        m.removeByIds(chairId, readInt(in), db);
                    }

                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Неверный пункт");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка!");
                System.out.println(e.getMessage());
            }
        }
    }

    private static boolean readConfirm(Scanner in) {
        while (true) {
            String line = in.nextLine().strip().toLowerCase();
            return line.equals("да");
        }
    }

    private static int readInt(Scanner in) {
        while (true) {
            try {
                String line = in.nextLine();
                return Integer.parseInt(line.trim());
            } catch (Exception e) {
                System.out.print("Введите целое число: ");
            }
        }
    }

    private static float readFloat(Scanner in) {
        while (true) {
            try {
                String line = in.nextLine();
                return Float.parseFloat(line.trim());
            } catch (Exception e) {
                System.out.print("Введите число: ");
            }
        }
    }

    public static <T> List<T> singleOrEmpty(T obj) {
        return obj == null ? List.of() : List.of(obj);
    }
}