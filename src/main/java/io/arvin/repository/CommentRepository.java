package io.arvin.repository;

import io.arvin.model.Comment;

public interface CommentRepository {
void storeComment(Comment comment);
}
