package brainbridge.model;

public class Answer {

    private int answerId;
    private String answer;
    private int questionId;
    private int answeredBy;

    public Answer() {
    }

    public Answer(int answerId, String answer, int questionId, int answeredBy) {
        this.answerId = answerId;
        this.answer = answer;
        this.questionId = questionId;
        this.answeredBy = answeredBy;
    }

    public int getAnswerId() {
        return answerId;
    }

    public void setAnswerId(int answerId) {
        this.answerId = answerId;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public int getQuestionId() {
        return questionId;
    }

    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    public int getAnsweredBy() {
        return answeredBy;
    }

    public void setAnsweredBy(int answeredBy) {
        this.answeredBy = answeredBy;
    }

    @Override
    public String toString() {
        return "Answer{" +
                "answerId=" + answerId +
                ", answer='" + answer + '\'' +
                ", questionId=" + questionId +
                ", answeredBy=" + answeredBy +
                '}';
    }
}