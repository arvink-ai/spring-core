package io.arvin.proxy;

import org.springframework.stereotype.Component;

import io.arvin.model.Comment;

@Component
public class SMSCommentNotificationProxy  implements CommentNotificationProxy{

    @Override
    public void sendComment(Comment comment) {
        System.out.println("sms from: "+ comment.getAuthor() + ":" + comment.getText());
    }
}
