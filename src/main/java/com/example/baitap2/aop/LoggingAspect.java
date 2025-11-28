package com.example.baitap2.aop;

import com.example.baitap2.exception.BadWordException;
import com.example.baitap2.model.Comment;
import org.springframework.stereotype.Component;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.AfterThrowing;

import java.time.LocalDateTime;

@Aspect
@Component
public class LoggingAspect {

    @AfterThrowing(
            pointcut = "execution(* com.example.baitap2.service.CommentService.save(..))",
            throwing = "ex"
    )
    public void logBadWord(JoinPoint joinPoint, BadWordException ex) {

        Comment comment = (Comment) joinPoint.getArgs()[0];

        System.err.println("=== BAD FEEDBACK DETECTED ===");
        System.err.println("Author: " + comment.getAuthor());
        System.err.println("Content: " + comment.getFeedback());
        System.err.println("Time: " + LocalDateTime.now());
        System.err.println("==============================");
    }
}
