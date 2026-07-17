public class Topic {

    private String topicName;
    private boolean completed;

    public Topic(String topicName) {
        this.topicName = topicName;
        this.completed = false;
    }

    public String getTopicName() {
        return topicName;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public void markPending() {
        completed = false;
    }

    @Override
    public String toString() {
        String status = completed ? "✔" : "✘";
        return status + " " + topicName;
    }

}