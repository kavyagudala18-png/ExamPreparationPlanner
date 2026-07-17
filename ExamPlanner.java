import java.util.ArrayList;

public class ExamPlanner {

    private ArrayList<Subject> subjects;

    public ExamPlanner() {
        subjects = new ArrayList<>();
    }

    public void addSubject(Subject subject) {
        subjects.add(subject);
        System.out.println("Subject added successfully!");
    }

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public Subject findSubject(String subjectName) {

        for (Subject subject : subjects) {

            if (subject.getSubjectName().equalsIgnoreCase(subjectName)) {
                return subject;
            }

        }

        return null;
    }

    public boolean deleteSubject(String subjectName) {

        Subject subject = findSubject(subjectName);

        if (subject != null) {
            subjects.remove(subject);
            return true;
        }

        return false;
    }

    public void markTopicCompleted(String subjectName, String topicName) {

        Subject subject = findSubject(subjectName);

        if (subject == null) {
            System.out.println("Subject not found.");
            return;
        }

        Topic topic = subject.findTopic(topicName);

        if (topic == null) {
            System.out.println("Topic not found.");
            return;
        }

        topic.markCompleted();
        System.out.println("Topic marked as completed.");
    }

    public void markTopicPending(String subjectName, String topicName) {

        Subject subject = findSubject(subjectName);

        if (subject == null) {
            System.out.println("Subject not found.");
            return;
        }

        Topic topic = subject.findTopic(topicName);

        if (topic == null) {
            System.out.println("Topic not found.");
            return;
        }

        topic.markPending();
        System.out.println("Topic marked as pending.");
    }

    public void showProgress(String subjectName) {

        Subject subject = findSubject(subjectName);

        if (subject == null) {
            System.out.println("Subject not found.");
            return;
        }

        System.out.println("Completed Topics : " + subject.getCompletedTopics());
        System.out.println("Total Topics     : " + subject.getTopics().size());
        System.out.printf("Progress         : %.2f%%\n", subject.getProgress());
    }

}