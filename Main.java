import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExamPlanner planner = new ExamPlanner();

        while (true) {

            System.out.println("\n========== EXAM PREPARATION PLANNER ==========");
            System.out.println("1. Add Subject");
            System.out.println("2. View Subjects");
            System.out.println("3. Add Topic");
            System.out.println("4. View Topics");
            System.out.println("5. Mark Topic Completed");
            System.out.println("6. Mark Topic Pending");
            System.out.println("7. Delete Topic");
            System.out.println("8. Delete Subject");
            System.out.println("9. Search Subject");
            System.out.println("10. Show Progress");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Subject Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Exam Date (yyyy-mm-dd): ");
                    LocalDate examDate = LocalDate.parse(sc.nextLine());

                    System.out.print("Enter Study Hours: ");
                    int hours = sc.nextInt();
                    sc.nextLine();

                    planner.addSubject(new Subject(name, examDate, hours));
                    break;

                case 2:

                    if (planner.getSubjects().isEmpty()) {
                        System.out.println("No subjects available.");
                    } else {

                        for (Subject s : planner.getSubjects()) {

                            System.out.println("--------------------------------");
                            System.out.println("Subject : " + s.getSubjectName());
                            System.out.println("Exam Date : " + s.getExamDate());
                            System.out.println("Study Hours : " + s.getStudyHours());

                        }

                    }

                    break;

                case 3:

                    System.out.print("Enter Subject Name: ");
                    String subjectName = sc.nextLine();

                    Subject subject = planner.findSubject(subjectName);

                    if (subject == null) {
                        System.out.println("Subject not found.");
                    } else {

                        System.out.print("Enter Topic Name: ");
                        String topicName = sc.nextLine();

                        subject.addTopic(topicName);
                        System.out.println("Topic added successfully.");

                    }

                    break;

                case 4:

                    System.out.print("Enter Subject Name: ");
                    subjectName = sc.nextLine();

                    subject = planner.findSubject(subjectName);

                    if (subject == null) {
                        System.out.println("Subject not found.");
                    } else {

                        if (subject.getTopics().isEmpty()) {
                            System.out.println("No topics available.");
                        } else {

                            System.out.println("\nTopics:");

                            for (Topic t : subject.getTopics()) {
                                System.out.println(t);
                            }

                        }

                    }

                    break;

                case 5:

                    System.out.print("Enter Subject Name: ");
                    subjectName = sc.nextLine();

                    System.out.print("Enter Topic Name: ");
                    String completedTopic = sc.nextLine();

                    planner.markTopicCompleted(subjectName, completedTopic);

                    break;

                case 6:

                    System.out.print("Enter Subject Name: ");
                    subjectName = sc.nextLine();

                    System.out.print("Enter Topic Name: ");
                    String pendingTopic = sc.nextLine();

                    planner.markTopicPending(subjectName, pendingTopic);

                    break;

                case 7:

                    System.out.print("Enter Subject Name: ");
                    subjectName = sc.nextLine();

                    subject = planner.findSubject(subjectName);

                    if (subject == null) {
                        System.out.println("Subject not found.");
                    } else {

                        System.out.print("Enter Topic Name: ");
                        String deleteTopic = sc.nextLine();

                        if (subject.removeTopic(deleteTopic))
                            System.out.println("Topic deleted successfully.");
                        else
                            System.out.println("Topic not found.");

                    }

                    break;

                case 8:

                    System.out.print("Enter Subject Name: ");
                    subjectName = sc.nextLine();

                    if (planner.deleteSubject(subjectName))
                        System.out.println("Subject deleted successfully.");
                    else
                        System.out.println("Subject not found.");

                    break;

                case 9:

                    System.out.print("Enter Subject Name: ");
                    subjectName = sc.nextLine();

                    subject = planner.findSubject(subjectName);

                    if (subject == null) {
                        System.out.println("Subject not found.");
                    } else {

                        System.out.println("\nSubject Found");
                        System.out.println("Name : " + subject.getSubjectName());
                        System.out.println("Exam Date : " + subject.getExamDate());
                        System.out.println("Study Hours : " + subject.getStudyHours());

                    }

                    break;

                case 10:

                    System.out.print("Enter Subject Name: ");
                    subjectName = sc.nextLine();

                    planner.showProgress(subjectName);

                    break;

                case 11:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");

            }

        }

    }

}