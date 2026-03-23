package nl.novi.les16.les16security;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello(@AuthenticationPrincipal Jwt jwt) {
        if (jwt != null) {
            return "Hello " + jwt.getClaimAsString("preferred_username");
        }
        else {
            return "Hello Stranger!";
        }
    }

    @GetMapping("/secret")
    public String tellSecret() {
        return "secret....";
    }
}
