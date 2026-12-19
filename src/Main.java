import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        AdministrativePersonal dean = new AdministrativePersonal(101, "Иванов И.И.", "ivanov@vsu.ru", "Декан");
        Faculty fkn = new Faculty("Факультет компьютерных наук", dean);

        System.out.print("Введите название кафедры: ");
        String instName = scanner.nextLine();
        System.out.print("Введите адрес кафедры: ");
        String instAddress = scanner.nextLine();

        Institute institute = new Institute(instName, instAddress, new ArrayList<ResearchStaff>());
        fkn.getInstitutes().add(institute);

        Lecturer lecturer = new Lecturer(102, "Петров П.П.", "petrov@vsu.ru", "Искусственный интеллект", 18);
        institute.getResearchStaff().add(lecturer);

        System.out.print("Введите название учебного курса: ");
        String courseName = scanner.nextLine();
        Course course = new Course("CS-101", courseName, 4);
        lecturer.teach(course);

        Project project = new Project(new Date(), "Нейросетевой анализ", new Date());
        ProjectParticipation participation = new ProjectParticipation(120, project, lecturer);

        System.out.println("\n--- Сводка по университету ---");
        System.out.println("Факультет: " + fkn.getName() + ", декан: " + fkn.getDean().getName());
        System.out.println("Кафедра: " + institute.getName() + " (" + institute.getAddress() + ")");
        System.out.println("Преподаватель: " + lecturer.getName() + ", ведёт курс: " + course.getName());
        System.out.println("Участие в проекте «" + project.getName() + "»: " + participation.getHours() + " ч.");
        System.out.println("Всего сотрудников в базе: " + Employee.getCounter());
    }
}
