package lk.ac.Sliit.Online.Exam.Management.System.Repositary;



import com.exam.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Long> {

    List<Result> findByUserId(Long userId);
}
