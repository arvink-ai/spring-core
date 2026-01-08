package io.arvin.processor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import io.arvin.model.Comment;
import io.arvin.repository.CommentRepository;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Component
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
public class CommentProcessor {
    private CommentRepository commentRepository;
    private Comment comment;

    @Autowired
    public CommentProcessor(CommentRepository repo){
        this.commentRepository = repo;
    }
    public boolean validateComment(){ // it changes 
        System.out.println("It followed all social media publishing rules of twitter posting. add ok to text.");
        return true; //
    }
    public void logComment(){
        System.out.println("message comment logged.Add timetamp to comment");
        commentRepository.storeComment(comment);
    }
}
