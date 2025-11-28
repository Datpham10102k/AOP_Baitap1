package com.example.baitap2.repository;

import com.example.baitap2.model.Comment;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class CommentRepository implements ICommentRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void save(Comment comment) {
        // new entities: persist; detached/managed logic handled at service layer if needed
        em.persist(comment);
    }

    @Override
    public List<Comment> getTodayComments() {
        return em.createQuery(
                        "SELECT c FROM Comment c WHERE c.date = :today ORDER BY c.id DESC", Comment.class)
                .setParameter("today", LocalDate.now())
                .getResultList();
    }

    @Override
    public void like(Long id) {
        Comment c = em.find(Comment.class, id);
        if (c != null) {
            c.setLikes(c.getLikes() + 1);
            em.merge(c);
        }
    }
}
