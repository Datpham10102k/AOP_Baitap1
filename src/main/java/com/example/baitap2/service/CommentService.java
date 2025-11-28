package com.example.baitap2.service;

import com.example.baitap2.exception.BadWordException;
import com.example.baitap2.model.Comment;
import com.example.baitap2.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
@Transactional
public class CommentService implements ICommentService {

    private List<String> badWords = Arrays.asList("lol", "dm", "cc", "shit");

    @Override
    public void save(Comment comment) {
        String content = comment.getFeedback().toLowerCase();

        for (String bw : badWords) {
            if (content.contains(bw)) {
                throw new BadWordException("Feedback chứa từ ngữ không phù hợp!");
            }
        }

        repo.save(comment);
    }

    @Autowired
    private CommentRepository repo;

    @Override
    public List<Comment> today() {
        return repo.getTodayComments();
    }

    @Override
    public void like(Long id) {
        repo.like(id);
    }
}
