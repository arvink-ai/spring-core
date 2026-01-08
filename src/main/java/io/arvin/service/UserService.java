package io.arvin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import io.arvin.model.Comment;
import io.arvin.proxy.CommentNotificationProxy;
import io.arvin.repository.CommentRepository;
import lombok.Getter;

@Component
@Lazy
public class UserService {

    @Getter
    private CommentRepository commentRepository;
    private CommentNotificationProxy proxy;

    @Autowired
    public UserService(CommentRepository repo, @Qualifier("PUSH") CommentNotificationProxy proxy){
        this.commentRepository = repo;
        this.proxy = proxy;
        System.out.println("user service inited");
    }

    public void publishComment(Comment comment){
        commentRepository.storeComment(comment);
        proxy.sendComment(comment);
    }
}