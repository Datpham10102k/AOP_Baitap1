package com.example.baitap2.repository;


import com.example.baitap2.model.Comment;

import java.util.List;

public interface ICommentRepository {

    void save(Comment comment);

    List<Comment> getTodayComments();

    void like(Long id);
}
