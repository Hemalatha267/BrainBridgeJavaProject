package brainbridge.model;

public class Question {

    private int questionId;
    private String title;
    private String description;
    private String subject;
    private int askedBy;

    public Question() {
    }

    public Question(int questionId, String title, String description, String subject, int askedBy) {
        this.questionId = questionId;
        this.title = title;
        this.description = description;
        this.subject = subject;
        this.askedBy = askedBy;
    }

    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getAskedBy() {
        return askedBy;
    }

    public void setAskedBy(int askedBy) {
        this.askedBy = askedBy;
    }

    @Override
    public String toString() {
        return "Question{" +
                "questionId=" + questionId +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", subject='" + subject + '\'' +
                ", askedBy=" + askedBy +
                '}';
    }
}