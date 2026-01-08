package io.arvin.repository;

import org.springframework.stereotype.Component;

import io.arvin.model.Comment;

@Component
public class DBCommentRepository  implements CommentRepository{

    @Override
    public void storeComment(Comment comment) {
        System.out.println("Saved in databse the comment by-> " + comment.getAuthor() + ": " + comment.getText());
    }
}
