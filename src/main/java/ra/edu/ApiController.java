package ra.edu;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final BmiService bmiService;

    public ApiController(BmiService bmiService) {
        this.bmiService = bmiService;
    }

    @GetMapping("/test")
    public String test() {
        return "test";
    }

    @GetMapping("/bmi")
    public BmiService.BmiResult calculateBmi(
            @RequestParam double weight,
            @RequestParam double height) {
        return bmiService.calculate(weight, height);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleInvalidInput(IllegalArgumentException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception.getMessage());
    }
}
