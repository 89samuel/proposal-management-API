package dio.proposalmanagement.auth.infrastructure.http;

import dio.proposalmanagement.auth.infrastructure.persistence.entity.User;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Controller {

    @GetMapping
    public String hello(@AuthenticationPrincipal User user) {
        return "Hello World " + user.getId();
    }

    @GetMapping("/influence")
    @PreAuthorize("hasRole('influencer')")
    public String influenceEndpoint(){
        return "Hello influence";
    }

    @GetMapping("/brand")
    @PreAuthorize("hasRole('brand')")
    public String brandEndpoint(){
        return "Hello brand";
    }
}
