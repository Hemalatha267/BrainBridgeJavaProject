package brainbridge.dao;

import brainbridge.model.Answer;
import brainbridge.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnswerDAOImpl implements AnswerDAO {

    @Override
    public boolean addAnswer(Answer answer) {

        String sql = "INSERT INTO answers(answer,question_id,answered_by) VALUES(?,?,?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, answer.getAnswer());
            ps.setInt(2, answer.getQuestionId());
            ps.setInt(3, answer.getAnsweredBy());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<Answer> viewAnswers(int questionId) {

        List<Answer> answerList = new ArrayList<>();

        String sql = "SELECT * FROM answers WHERE question_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, questionId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Answer answer = new Answer();

                answer.setAnswerId(rs.getInt("answer_id"));
                answer.setQuestionId(rs.getInt("question_id"));
                answer.setAnsweredBy(rs.getInt("answered_by"));
                answer.setAnswer(rs.getString("answer"));

                answerList.add(answer);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return answerList;
    }

    @Override
    public List<Answer> viewAllAnswers() {

        List<Answer> answerList = new ArrayList<>();

        String sql = "SELECT * FROM answers";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Answer answer = new Answer();

                answer.setAnswerId(rs.getInt("answer_id"));
                answer.setQuestionId(rs.getInt("question_id"));
                answer.setAnsweredBy(rs.getInt("answered_by"));
                answer.setAnswer(rs.getString("answer"));

                answerList.add(answer);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return answerList;
    }

    @Override
    public boolean deleteAnswer(int answerId) {

        String sql = "DELETE FROM answers WHERE answer_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, answerId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}