package txu.uyen.mainapp.api;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/uyen")
@RequiredArgsConstructor
public class TestApi {

    @GetMapping(value = "/test")
    public String test() {
        return "This API is only accessible from users with administrator roles. KKKK";
    }
}
