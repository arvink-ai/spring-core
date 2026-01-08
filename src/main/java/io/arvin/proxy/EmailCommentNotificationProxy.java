package io.arvin.proxy;

import org.springframework.stereotype.Component;

import io.arvin.model.Comment;

@Component
public class EmailCommentNotificationProxy implements CommentNotificationProxy{

    @Override
    public void sendComment(Comment comment) {
        System.out.println("email from: "+ comment.getAuthor() + ":" + comment.getText());
    }

}
