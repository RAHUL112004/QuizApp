package feign;

import java.util.List;
import com.example.demo.Service.QuizService;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.Quiz.QuestionWrapper;
import org.springframework.cloud.openfeign.EnableFeignClients;

@FeignClient(name = "QUESTIONSERVICE") 
@EnableFeignClients(basePackages = "feign") 
public interface QuizFeign {

    @GetMapping("Question/generate")
    ResponseEntity<List<Integer>> getQuestionForQuiz(@RequestParam String category);

    @PostMapping("Question/getQuestion")
    ResponseEntity<List<QuestionWrapper>> getQuestion(@RequestBody List<Integer> questionIds);
}
