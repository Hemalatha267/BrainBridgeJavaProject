package brainbridge.dao;

import brainbridge.model.Question;
import brainbridge.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAOImpl implements QuestionDAO {

    @Override
    public boolean askQuestion(Question question) {

        String sql = "INSERT INTO questions(title,description,subject,asked_by) VALUES(?,?,?,?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, question.getTitle());
            ps.setString(2, question.getDescription());
            ps.setString(3, question.getSubject());
            ps.setInt(4, question.getAskedBy());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<Question> viewQuestions() {

        List<Question> questionList = new ArrayList<>();

        String sql = "SELECT * FROM questions";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Question question = new Question();

                question.setQuestionId(rs.getInt("question_id"));
                question.setTitle(rs.getString("title"));
                question.setDescription(rs.getString("description"));
                question.setSubject(rs.getString("subject"));
                question.setAskedBy(rs.getInt("asked_by"));

                questionList.add(question);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return questionList;
    }

    @Override
    public boolean deleteQuestion(int questionId) {

        String sql = "DELETE FROM questions WHERE question_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, questionId);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}