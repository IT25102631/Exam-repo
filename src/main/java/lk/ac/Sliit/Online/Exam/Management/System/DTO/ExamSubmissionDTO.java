package lk.ac.Sliit.Online.Exam.Management.System.DTO;



import lombok.Data;
import java.util.Map;

@Data
public class ExamSubmissionDTO {

    private Long userId;
    private Long examId;

    // questionId -> answer
    private Map<Long, String> answers;
}
