package uis;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.format.DateTimeParseException;

public class Main {
    private static final Scanner IN = new Scanner(System.in);
    private static final University university = new University("ВГУ");
    private static final List<Project> projects = new ArrayList<>();
    private static final List<Course> courses = new ArrayList<>();

    public static void main(String[] args) {
        seed();
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Выбор: ");
            try {
                switch (choice) {
                    case 1: printStructure(); break;
                    case 2: addResearcher(); break;
                    case 3: attachResearcher(); break;
                    case 4: joinProject(); break;
                    case 5: assignCourse(); break;
                    case 6: showWorkload(); break;
                    case 7: appointDean(); break;
                    case 8: removeEmployee(); break;
                    case 9: addProject(); break;
                    case 0: running = false; break;
                    default: System.out.println("Неизвестный пункт меню.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Университетская информационная система");
        System.out.println("1. Показать структуру университета");
        System.out.println("2. Добавить научного сотрудника");
        System.out.println("3. Прикрепить сотрудника к кафедре");
        System.out.println("4. Включить сотрудника в проект");
        System.out.println("5. Назначить курс преподавателю");
        System.out.println("6. Показать нагрузку сотрудника");
        System.out.println("7. Назначить декана");
        System.out.println("8. Удалить сотрудника");
        System.out.println("9. Добавить проект");
        System.out.println("0. Выход");
    }

    private static void printStructure() {
        System.out.println("Университет: " + university.getName()
                + ", сотрудников: " + university.getNumberOfEmployees());
        for (Faculty f : university.getFaculties()) {
            Employee dean = f.getDean();
            System.out.println(" Факультет: " + f.getName()
                    + ", декан: " + (dean == null ? "не назначен" : dean.getName()));
            for (Institute i : f.getInstitutes()) {
                System.out.println("   Кафедра: " + i.getName() + " (" + i.getAddress() + ")");
                for (ResearchStaff r : i.getResearchers()) {
                    System.out.println("     - " + r.getName() + ", область: " + r.getResearchArea()
                            + (r instanceof Lecturer ? " [преподаватель]" : ""));
                }
            }
        }
    }

    private static void addResearcher() {
        String ssn = readUniqueSsn("Социальный код: ");
        String name = readNonEmpty("Имя: ");
        String email = readEmail("E-mail: ");
        String area = readNonEmpty("Область исследований: ");
        boolean lecturer = readYesNo("Ведёт учебные курсы? (y/n): ");
        Institute institute = chooseInstitute();
        if (institute == null) {
            System.out.println("Сотрудник не создан: его нужно прикрепить хотя бы к одной кафедре.");
            return;
        }
        ResearchStaff r = lecturer
                ? new Lecturer(ssn, name, email, area)
                : new ResearchStaff(ssn, name, email, area);
        university.addEmployee(r);
        r.attachToInstitute(institute);
        System.out.println("Добавлен: " + r);
    }

    private static void addProject() {
        String name = readNonEmpty("Название проекта: ");
        try {
            LocalDate start = LocalDate.parse(readLine("Дата начала (гггг-мм-дд): "));
            LocalDate end = LocalDate.parse(readLine("Дата окончания (гггг-мм-дд): "));
            Project project = new Project(name, start, end);
            projects.add(project);
            System.out.println("Проект добавлен: " + project);
        } catch (DateTimeParseException e) {
            System.out.println("Неверный формат даты. Нужен вид 2026-09-01.");
        }
    }

    private static void removeEmployee() {
        Employee e = choose("Сотрудники:", university.getEmployees());
        if (e == null) {
            return;
        }
        if (readYesNo("Удалить " + e.getName() + "? (y/n): ")) {
            university.removeEmployee(e);
            System.out.println("Сотрудник удалён: " + e.getName());
        } else {
            System.out.println("Удаление отменено.");
        }
    }

    private static void attachResearcher() {
        ResearchStaff r = choose("Научные сотрудники:", researchers());
        Institute i = chooseInstitute();
        if (r != null && i != null) {
            r.attachToInstitute(i);
            System.out.println(r.getName() + " прикреплён к кафедре «" + i.getName() + "».");
        }
    }

    private static void joinProject() {
        ResearchStaff r = choose("Научные сотрудники:", researchers());
        Project p = choose("Проекты:", projects);
        if (r != null && p != null) {
            int hours = readInt("Количество часов: ");
            r.joinProject(p, hours);
            System.out.println(r.getName() + " включён в проект «" + p.getName() + "» на " + hours + " ч.");
        }
    }

    private static void assignCourse() {
        Lecturer l = choose("Преподаватели:", lecturers());
        Course c = choose("Курсы:", courses);
        if (l != null && c != null) {
            l.assignCourse(c);
            System.out.println(l.getName() + " ведёт курс «" + c.getName() + "».");
        }
    }

    private static void showWorkload() {
        ResearchStaff r = choose("Научные сотрудники:", researchers());
        if (r == null) {
            return;
        }
        System.out.println("Сотрудник: " + r.getName() + ", e-mail: " + r.getEmail());
        System.out.println("Проекты (всего часов: " + r.getTotalProjectHours() + "):");
        for (ProjectAssignment a : r.getAssignments()) {
            System.out.println("  - " + a.getProject().getName() + ": " + a.getHours() + " ч.");
        }
        if (r instanceof Lecturer) {
            Lecturer l = (Lecturer) r;
            System.out.println("Курсы (часов в неделю: " + l.getWeeklyHours() + "):");
            for (Course c : l.getCourses()) {
                System.out.println("  - " + c);
            }
        }
    }

    private static void appointDean() {
        Faculty f = choose("Факультеты:", university.getFaculties());
        Employee e = choose("Сотрудники:", university.getEmployees());
        if (f != null && e != null) {
            f.setDean(e);
            System.out.println("Декан факультета «" + f.getName() + "»: " + e.getName());
        }
    }

    private static Institute chooseInstitute() {
        List<Institute> all = new ArrayList<>();
        for (Faculty f : university.getFaculties()) {
            all.addAll(f.getInstitutes());
        }
        return choose("Кафедры:", all);
    }

    private static List<ResearchStaff> researchers() {
        List<ResearchStaff> result = new ArrayList<>();
        for (Employee e : university.getEmployees()) {
            if (e instanceof ResearchStaff) {
                result.add((ResearchStaff) e);
            }
        }
        return result;
    }

    private static List<Lecturer> lecturers() {
        List<Lecturer> result = new ArrayList<>();
        for (Employee e : university.getEmployees()) {
            if (e instanceof Lecturer) {
                result.add((Lecturer) e);
            }
        }
        return result;
    }

    private static <T> T choose(String title, List<T> items) {
        if (items.isEmpty()) {
            System.out.println("Список пуст.");
            return null;
        }
        System.out.println(title);
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
        int n = readInt("Номер: ");
        if (n < 1 || n > items.size()) {
            System.out.println("Неверный номер.");
            return null;
        }
        return items.get(n - 1);
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return IN.nextLine().trim();
    }

    private static int readInt(String prompt) {
        try {
            return Integer.parseInt(readLine(prompt));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("Поле не может быть пустым.");
        }
    }

    private static String readEmail(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
                return s;
            }
            System.out.println("Неверный e-mail, пример: name@mail.ru");
        }
    }

    private static boolean readYesNo(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s.equalsIgnoreCase("y")) {
                return true;
            }
            if (s.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Введите y или n латинскими буквами (проверьте раскладку).");
        }
    }

    private static String readUniqueSsn(String prompt) {
        while (true) {
            String ssn = readNonEmpty(prompt);
            boolean exists = false;
            for (Employee e : university.getEmployees()) {
                if (e.getSsn().equals(ssn)) {
                    exists = true;
                }
            }
            if (!exists) {
                return ssn;
            }
            System.out.println("Сотрудник с таким кодом уже есть.");
        }
    }

    private static void seed() {
        Faculty fkn = new Faculty("ФКН");
        university.addFaculty(fkn);
        Institute is = new Institute("Кафедра информационных систем", "Университетская пл., 1");
        Institute po = new Institute("Кафедра программирования и ИТ", "Университетская пл., 1");
        fkn.addInstitute(is);
        fkn.addInstitute(po);

        ResearchStaff dean = new ResearchStaff("111-11-1111", "Иванов И.И.", "ivanov@uni.ru", "Базы данных");
        university.addEmployee(dean);
        dean.attachToInstitute(is);
        fkn.setDean(dean);

        Lecturer lecturer = new Lecturer("222-22-2222", "Петров П.П.", "petrov@uni.ru", "Проектирование ИС");
        university.addEmployee(lecturer);
        lecturer.attachToInstitute(is);

        Course course = new Course(101, "Проектирование информационных систем", 4);
        courses.add(course);
        lecturer.assignCourse(course);

        Project project = new Project("UIS", LocalDate.of(2026, 9, 1), LocalDate.of(2027, 6, 30));
        projects.add(project);
        lecturer.joinProject(project, 120);
    }
}