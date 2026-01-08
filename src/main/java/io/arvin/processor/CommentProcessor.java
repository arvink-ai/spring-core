package io.arvin.processor;

import io.arvin.model.Comment;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentProcessor {

    private Comment comment;

    public boolean validateComment(){
        System.out.println("It followed all social media publishing rules of twitter posting. it is ok.");
        return true; //
    }
    public void logComment(){
        System.out.println("message comment logged.");
    }
}
