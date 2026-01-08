package io.arvin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import io.arvin.model.Comment;
import io.arvin.proxy.CommentNotificationProxy;
import lombok.Getter;

@Component
@Lazy
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
public class CommentService {

    @Getter
    private CommentNotificationProxy proxy;

    private ApplicationContext context;
    @Autowired
    public CommentService(ApplicationContext context, @Qualifier("PUSH") CommentNotificationProxy proxy){
        this.proxy = proxy;
        this.context = context;
        System.out.println("comment service inited");
    }

    public void publishComment(Comment comment){
        var processor = context.getBean(io.arvin.processor.CommentProcessor.class);
        processor.setComment(comment);
        if(processor.validateComment()){
            processor.logComment();
            proxy.sendComment(comment);
        }

    }
}
