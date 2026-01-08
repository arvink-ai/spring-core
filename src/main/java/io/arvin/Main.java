package io.arvin;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import io.arvin.model.Comment;
import io.arvin.service.CommentService;
import io.arvin.service.UserService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(ProjectConfig.class)) {
            var comment = new Comment();
            comment.setAuthor("Arvin");
            comment.setText("Hello Sidd");
            var service = context.getBean(CommentService.class);
            var service2 = context.getBean(CommentService.class);
            System.out.println("different instances of comment service:" + (service != service2));
            var userService = context.getBean(UserService.class);
            System.out.println("same instace of repo in both services:" + (service.getCommentRepository() == userService.getCommentRepository()));
        }
    }
}