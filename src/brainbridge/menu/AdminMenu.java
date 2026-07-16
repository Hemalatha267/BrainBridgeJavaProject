package brainbridge.menu;

import brainbridge.model.Answer;
import brainbridge.model.Question;
import brainbridge.model.Resource;
import brainbridge.model.User;

import brainbridge.service.AnswerService;
import brainbridge.service.QuestionService;
import brainbridge.service.ResourceService;
import brainbridge.service.UserService;

import java.util.List;
import java.util.Scanner;

public class AdminMenu {

    Scanner sc = new Scanner(System.in);

    UserService userService = new UserService();

    ResourceService resourceService = new ResourceService();

    QuestionService questionService = new QuestionService();

    AnswerService answerService = new AnswerService();
    public void showMenu() {

        int choice;

        do {

            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. View Users");
            System.out.println("2. View Resources");
            System.out.println("3. View Questions");
            System.out.println("4. View Answers");
            System.out.println("5. Delete User");
            System.out.println("6. Delete Resource");
            System.out.println("7. Delete Question");
            System.out.println("8. Delete Answer");
            System.out.println("9. Logout");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    List<User> users = userService.viewUsers();

                    if(users.isEmpty()){

                        System.out.println("No Users Found.");

                    }else{

                        System.out.println("\n========== USERS ==========");

                        for(User user : users){

                            System.out.println("--------------------------------");
                            System.out.println("User ID    : " + user.getUserId());
                            System.out.println("Name       : " + user.getName());
                            System.out.println("Email      : " + user.getEmail());
                            System.out.println("Department : " + user.getDepartment());
                            System.out.println("Semester   : " + user.getSemester());
                            System.out.println("Role       : " + user.getRole());
                            System.out.println("--------------------------------");
                        }

                    }

                    break;

                case 2:

                    List<Resource> resources = resourceService.viewResources();

                    if(resources.isEmpty()){

                        System.out.println("No Resources Found.");

                    }else{

                        for(Resource r : resources){

                            System.out.println("--------------------------------");
                            System.out.println("Resource ID : " + r.getResourceId());
                            System.out.println("Title       : " + r.getTitle());
                            System.out.println("Subject     : " + r.getSubject());
                            System.out.println("Type        : " + r.getResourceType());
                            System.out.println("--------------------------------");

                        }

                    }

                    break;

                case 3:

                    List<Question> questions = questionService.viewQuestions();

                    if(questions.isEmpty()){

                        System.out.println("No Questions Found.");

                    }else{

                        for(Question q : questions){

                            System.out.println("--------------------------------");
                            System.out.println("Question ID : " + q.getQuestionId());
                            System.out.println("Title       : " + q.getTitle());
                            System.out.println("Subject     : " + q.getSubject());
                            System.out.println("--------------------------------");

                        }

                    }

                    break;

                case 4:

                    List<Answer> answers = answerService.viewAllAnswers();

                    if (answers.isEmpty()) {

                        System.out.println("No Answers Found.");

                    } else {

                        System.out.println("\n========== ANSWERS ==========");

                        for (Answer a : answers) {

                            System.out.println("--------------------------------");
                            System.out.println("Answer ID    : " + a.getAnswerId());
                            System.out.println("Question ID  : " + a.getQuestionId());
                            System.out.println("Answer       : " + a.getAnswer());
                            System.out.println("Answered By  : " + a.getAnsweredBy());
                            System.out.println("--------------------------------");
                        }
                    }

                    break;

                case 5:

                    System.out.print("Enter User ID : ");

                    int userId = sc.nextInt();

                    if(userService.deleteUser(userId)){

                        System.out.println("User Deleted Successfully!");

                    }else{

                        System.out.println("Delete Failed!");

                    }

                    break;
                case 6:

                    System.out.print("Enter Resource ID : ");

                    int resourceId = sc.nextInt();

                    if(resourceService.deleteResource(resourceId)){

                        System.out.println("Resource Deleted Successfully!");

                    }else{

                        System.out.println("Delete Failed!");

                    }

                    break;

                case 7:

                    System.out.print("Enter Question ID : ");

                    int questionId = sc.nextInt();

                    if(questionService.deleteQuestion(questionId)){

                        System.out.println("Question Deleted Successfully!");

                    }else{

                        System.out.println("Delete Failed!");

                    }

                    break;

                case 8:

                    System.out.print("Enter Answer ID : ");

                    int answerId = sc.nextInt();

                    if(answerService.deleteAnswer(answerId)){

                        System.out.println("Answer Deleted Successfully!");

                    }else{

                        System.out.println("Delete Failed!");

                    }

                    break;

                case 9:
                    System.out.println("Logged Out");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 9);

    }

}