package lk.ac.Sliit.Online.Exam.Management.System.Controller;


import com.exam.dto.ExamSubmissionDTO;
import com.exam.model.Result;
import com.exam.service.ResultService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/results")
@CrossOrigin
public class ResultController {

    private final ResultService service;

    public ResultController(ResultService service) {
        this.service = service;
    }

    // SUBMIT EXAM
    @PostMapping("/submit")
    public Result submit(@RequestBody ExamSubmissionDTO dto) {
        return service.submitExam(dto);
    }

    // GET USER RESULTS
    @GetMapping("/user/{userId}")
    public List<Result> getUserResults(@PathVariable Long userId) {
        return service.getUserResults(userId);
    }
}
