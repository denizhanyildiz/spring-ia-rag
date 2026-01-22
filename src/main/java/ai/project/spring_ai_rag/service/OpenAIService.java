package ai.project.spring_ai_rag.service;

import ai.project.spring_ai_rag.model.Answer;
import ai.project.spring_ai_rag.model.Question;

/**
 * Created by jt, Spring Framework Guru.
 */
public interface OpenAIService {

    Answer getAnswer(Question question);
}