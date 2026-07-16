package brainbridge.dao;

import brainbridge.model.Answer;

import java.util.List;

public interface AnswerDAO {

    boolean addAnswer(Answer answer);

    List<Answer> viewAnswers(int questionId);

    List<Answer> viewAllAnswers();

    boolean deleteAnswer(int answerId);
}