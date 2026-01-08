package io.arvin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import io.arvin.model.Comment;
import io.arvin.processor.CommentProcessor;
import io.arvin.proxy.CommentNotificationProxy;
import io.arvin.repository.CommentRepository;
import lombok.Getter;

@Component
@Lazy
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
public class CommentService {

    @Getter
    private CommentRepository commentRepository;
    private CommentNotificationProxy proxy;

    @Autowired
    public CommentService(CommentRepository repo, @Qualifier("PUSH") CommentNotificationProxy proxy){
        this.commentRepository = repo;
        this.proxy = proxy;
        System.out.println("comment service inited");
    }

    public void publishComment(Comment comment){
        var processor = new CommentProcessor();
        processor.setComment(comment);
        if(processor.validateComment()){
            processor.logComment();
            commentRepository.storeComment(comment);
            proxy.sendComment(comment);
        }

    }
}
