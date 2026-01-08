package io.arvin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import io.arvin.model.Comment;
import io.arvin.proxy.CommentNotificationProxy;
import io.arvin.repository.CommentRepository;

@Component
public class CommentService {

    private CommentRepository repo;
    private CommentNotificationProxy proxy;

    @Autowired
    public CommentService(CommentRepository repo, @Qualifier("PUSH") CommentNotificationProxy proxy){
        this.repo = repo;
        this.proxy = proxy;
    }

    public void publishComment(Comment comment){
        repo.storeComment(comment);
        proxy.sendComment(comment);
    }
}
