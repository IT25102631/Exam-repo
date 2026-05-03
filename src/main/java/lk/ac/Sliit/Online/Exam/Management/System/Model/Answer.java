package lk.ac.Sliit.Online.Exam.Management.System.Model;



import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "answers")
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long questionId;
    private String userAnswer;
    private boolean correct;

    @ManyToOne
    @JoinColumn(name = "result_id")
    private Result result;
}
