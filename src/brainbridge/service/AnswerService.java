package brainbridge.service;

import brainbridge.dao.AnswerDAO;
import brainbridge.dao.AnswerDAOImpl;
import brainbridge.model.Answer;

import java.util.List;

public class AnswerService {

    private AnswerDAO answerDAO = new AnswerDAOImpl();

    public boolean addAnswer(Answer answer) {
        return answerDAO.addAnswer(answer);
    }

    public List<Answer> viewAnswers(int questionId) {
        return answerDAO.viewAnswers(questionId);
    }

        public List<Answer> viewAllAnswers() {
            return answerDAO.viewAllAnswers();
        }


    public boolean deleteAnswer(int answerId) {
        return answerDAO.deleteAnswer(answerId);
    }

}