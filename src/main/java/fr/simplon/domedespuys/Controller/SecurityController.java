package fr.simplon.domedespuys.Controller;

import fr.simplon.domedespuys.Service.JwtAuthenticatorService;
import fr.simplon.domedespuys.dto.JwtResponse;
import fr.simplon.domedespuys.dto.LoginDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class SecurityController {

    private JwtAuthenticatorService jwtAuthenticatorService;

    @PostMapping("/login")
    public JwtResponse login(@Valid @RequestBody LoginDTO dto) {
        return jwtAuthenticatorService.authenticate(dto);
    }

}