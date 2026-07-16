package brainbridge.menu;

import brainbridge.model.Resource;
import brainbridge.model.Question;
import brainbridge.model.Answer;
import brainbridge.service.AnswerService;
import brainbridge.service.ResourceService;
import brainbridge.service.QuestionService;


import java.util.List;

import java.util.List;
import java.util.Scanner;

public class StudentMenu {

    Scanner sc = new Scanner(System.in);
    ResourceService resourceService = new ResourceService();
    QuestionService questionService = new QuestionService();

    public void showMenu(int userId) {

        int choice;

        do {

            System.out.println("\n========== STUDENT MENU ==========");
            System.out.println("1. Upload Resource");
            System.out.println("2. View Resources");
            System.out.println("3. Search Resources");
            System.out.println("4. Delete Resource");
            System.out.println("5. Ask Doubt");
            System.out.println("6. View Doubts");
            System.out.println("7. Delete Doubt");
            System.out.println("8. Answer Doubt");
            System.out.println("9. View Answers");
            System.out.println("10. Delete Answer");
            System.out.println("11. Logout");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    Resource resource = new Resource();

                    System.out.print("Enter Title: ");
                    resource.setTitle(sc.nextLine());

                    System.out.print("Enter Subject: ");
                    resource.setSubject(sc.nextLine());

                    System.out.print("Enter Semester: ");
                    resource.setSemester(sc.nextInt());
                    sc.nextLine();

                    System.out.println("\nSelect Resource Type");
                    System.out.println("1. Notes");
                    System.out.println("2. Assignment");
                    System.out.println("3. PDF");
                    System.out.println("4. Previous Paper");
                    System.out.println("5. PPT");
                    System.out.println("6. Lab Manual");

                    System.out.print("Enter Choice: ");
                    int type = sc.nextInt();
                    sc.nextLine();

                    switch (type) {

                        case 1:
                            resource.setResourceType("NOTES");
                            break;

                        case 2:
                            resource.setResourceType("ASSIGNMENT");
                            break;

                        case 3:
                            resource.setResourceType("PDF");
                            break;

                        case 4:
                            resource.setResourceType("PREVIOUS_PAPER");
                            break;

                        case 5:
                            resource.setResourceType("PPT");
                            break;

                        case 6:
                            resource.setResourceType("LAB_MANUAL");
                            break;

                        default:
                            resource.setResourceType("NOTES");
                    }

                    System.out.print("Enter Description: ");
                    resource.setDescription(sc.nextLine());

                    System.out.print("Enter File Path: ");
                    resource.setFilePath(sc.nextLine());

                    resource.setUploadedBy(userId);

                    if (resourceService.uploadResource(resource)) {
                        System.out.println("\nResource Uploaded Successfully!");
                    } else {
                        System.out.println("\nUpload Failed!");
                    }

                    break;

                case 2:

                    List<Resource> resources = resourceService.viewResources();

                    if (resources.isEmpty()) {
                        System.out.println("No Resources Found.");
                    } else {
                        for (Resource r : resources) {
                            System.out.println(r);
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();

                    List<Resource> search = resourceService.searchBySubject(subject);

                    if (search.isEmpty()) {
                        System.out.println("No Resources Found.");
                    } else {
                        for (Resource r : search) {
                            System.out.println(r);
                        }
                    }

                    break;

                case 4:

                    System.out.print("Enter Resource ID: ");
                    int id = sc.nextInt();

                    if (resourceService.deleteResource(id)) {
                        System.out.println("Deleted Successfully!");
                    } else {
                        System.out.println("Delete Failed!");
                    }

                    break;
                case 5:

                    Question question = new Question();

                    System.out.print("Enter Question Title: ");
                    question.setTitle(sc.nextLine());

                    System.out.print("Enter Description: ");
                    question.setDescription(sc.nextLine());

                    System.out.print("Enter Subject: ");
                    question.setSubject(sc.nextLine());

                    question.setAskedBy(userId);

                    if (questionService.askQuestion(question)) {

                        System.out.println("\nQuestion Posted Successfully!");

                    } else {

                        System.out.println("\nFailed to Post Question!");

                    }

                    break;
                case 6:

                    List<Question> questions = questionService.viewQuestions();

                    if (questions.isEmpty()) {

                        System.out.println("\nNo Questions Found.");

                    } else {

                        System.out.println("\n========== QUESTIONS ==========");

                        for (Question q : questions) {

                            System.out.println("-----------------------------------");
                            System.out.println("Question ID : " + q.getQuestionId());
                            System.out.println("Title       : " + q.getTitle());
                            System.out.println("Subject     : " + q.getSubject());
                            System.out.println("Description : " + q.getDescription());
                            System.out.println("Asked By    : " + q.getAskedBy());
                            System.out.println("-----------------------------------");
                        }

                    }

                    break;
                case 7:

                    System.out.print("Enter Question ID to Delete: ");

                    int questionId = sc.nextInt();
                    sc.nextLine();

                    if (questionService.deleteQuestion(questionId)) {

                        System.out.println("\nQuestion Deleted Successfully!");

                    } else {

                        System.out.println("\nDelete Failed!");

                    }

                    break;
                case 8:

                    Answer answer = new Answer();

                    System.out.print("Enter Question ID: ");
                    answer.setQuestionId(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Enter Your Answer: ");
                    answer.setAnswer(sc.nextLine());

                    answer.setAnsweredBy(userId);

                    AnswerService answerService = new AnswerService();

                    if(answerService.addAnswer(answer)){

                        System.out.println("Answer Posted Successfully!");

                    }else{

                        System.out.println("Failed!");

                    }

                    break;
                case 9:

                    System.out.print("Enter Question ID: ");

                    int qid = sc.nextInt();
                    sc.nextLine();

                    AnswerService answerService2 = new AnswerService();

                    List<Answer> answers = answerService2.viewAnswers(qid);

                    if(answers.isEmpty()){

                        System.out.println("No Answers Found.");

                    }else{

                        for(Answer a : answers){

                            System.out.println("----------------------------------");
                            System.out.println("Answer ID : " + a.getAnswerId());
                            System.out.println("Answer : " + a.getAnswer());
                            System.out.println("Answered By : " + a.getAnsweredBy());
                            System.out.println("----------------------------------");

                        }

                    }

                    break;
                case 10:

                    System.out.print("Enter Answer ID: ");

                    int answerId = sc.nextInt();

                    AnswerService answerService3 = new AnswerService();

                    if(answerService3.deleteAnswer(answerId)){

                        System.out.println("Answer Deleted Successfully!");

                    }else{

                        System.out.println("Delete Failed!");

                    }

                    break;

                case 11:

                    System.out.println("Logged Out Successfully!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 11);
    }
}