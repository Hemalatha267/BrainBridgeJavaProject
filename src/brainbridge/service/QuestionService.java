package brainbridge.service;

import brainbridge.dao.QuestionDAO;
import brainbridge.dao.QuestionDAOImpl;
import brainbridge.model.Question;

import java.util.List;

public class QuestionService {

    private QuestionDAO questionDAO = new QuestionDAOImpl();

    public boolean askQuestion(Question question) {
        return questionDAO.askQuestion(question);
    }

    public List<Question> viewQuestions() {
        return questionDAO.viewQuestions();
    }

    public boolean deleteQuestion(int questionId) {
        return questionDAO.deleteQuestion(questionId);
    }

}