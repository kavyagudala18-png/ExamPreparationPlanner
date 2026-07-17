import java.time.LocalDate;
import java.util.ArrayList;

public class Subject {

    private String subjectName;
    private LocalDate examDate;
    private int studyHours;
    private ArrayList<Topic> topics;

    public Subject(String subjectName, LocalDate examDate, int studyHours) {
        this.subjectName = subjectName;
        this.examDate = examDate;
        this.studyHours = studyHours;
        this.topics = new ArrayList<>();
    }

    public String getSubjectName() {
        return subjectName;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public int getStudyHours() {
        return studyHours;
    }

    public ArrayList<Topic> getTopics() {
        return topics;
    }

    public void addTopic(String topicName) {
        topics.add(new Topic(topicName));
    }

    public boolean removeTopic(String topicName) {
        for (int i = 0; i < topics.size(); i++) {
            if (topics.get(i).getTopicName().equalsIgnoreCase(topicName)) {
                topics.remove(i);
                return true;
            }
        }
        return false;
    }

    public Topic findTopic(String topicName) {
        for (Topic topic : topics) {
            if (topic.getTopicName().equalsIgnoreCase(topicName)) {
                return topic;
            }
        }
        return null;
    }

    public int getCompletedTopics() {
        int count = 0;

        for (Topic topic : topics) {
            if (topic.isCompleted()) {
                count++;
            }
        }

        return count;
    }

    public double getProgress() {

        if (topics.isEmpty()) {
            return 0;
        }

        return (getCompletedTopics() * 100.0) / topics.size();
    }

}