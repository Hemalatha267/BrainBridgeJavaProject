package brainbridge.dao;

import brainbridge.model.Question;
import java.util.List;

public interface QuestionDAO {

    boolean askQuestion(Question question);

    List<Question> viewQuestions();

    boolean deleteQuestion(int questionId);

}