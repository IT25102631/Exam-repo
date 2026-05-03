package lk.ac.Sliit.Online.Exam.Management.System.Service;



import com.exam.dto.ExamSubmissionDTO;
import com.exam.model.*;
import com.exam.repository.ResultRepository;
import com.exam.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class ResultService {

    private final ResultRepository resultRepo;
    private final QuestionRepository questionRepo;

    public ResultService(ResultRepository resultRepo, QuestionRepository questionRepo) {
        this.resultRepo = resultRepo;
        this.questionRepo = questionRepo;
    }

    public Result submitExam(ExamSubmissionDTO dto) {

        List<Question> questions = questionRepo.findByExamId(dto.getExamId());

        int score = 0;
        List<Answer> answerList = new ArrayList<>();

        for (Question q : questions) {

            String userAnswer = dto.getAnswers().get(q.getId());

            boolean isCorrect = false;

            if (userAnswer != null) {
                isCorrect = q.checkAnswer(userAnswer); // 🔥 POLYMORPHISM
                if (isCorrect) score++;
            }

            Answer ans = new Answer();
            ans.setQuestionId(q.getId());
            ans.setUserAnswer(userAnswer);
            ans.setCorrect(isCorrect);

            answerList.add(ans);
        }

        Result result = new Result();
        result.setUserId(dto.getUserId());
        result.setExamId(dto.getExamId());
        result.setScore(score);
        result.setTotalQuestions(questions.size());
        result.setSubmittedAt(LocalDateTime.now());

        // link answers
        answerList.forEach(a -> a.setResult(result));
        result.setAnswers(answerList);

        return resultRepo.save(result);
    }

    public List<Result> getUserResults(Long userId) {
        return resultRepo.findByUserId(userId);
    }
}
