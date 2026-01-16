

import com.example.rdbms.MiniRdbmsApplication;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @PostMapping
    public String create(@RequestBody Map<String, Object> body) {
        MiniRdbmsApplication.engine.insert(
                "users",
                List.of(body.get("id"), body.get("name"))
        );
        return "OK";
    }

    @GetMapping
    public List<Map<String, Object>> list() {
        return MiniRdbmsApplication.engine.selectAll("users");
    }
}
