package com.forumhub.api.config;

import com.forumhub.api.domain.usuario.Usuario;
import com.forumhub.api.domain.usuario.UsuarioRepository;
import com.forumhub.api.infra.security.TokenService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.transaction.annotation.Transactional;

@Configuration
@Profile("dev")
public class DevTokenGeneratorService implements CommandLineRunner {

    private final TokenService tokenService;
    private final UsuarioRepository usuarioRepository;

    public DevTokenGeneratorService(TokenService tokenService, UsuarioRepository usuarioRepository) {
        this.tokenService = tokenService;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // NOTE: This assumes a user with the login 'testeuser@forumhub.com' exists in the database.
        String defaultUserLogin = "testeuser@forumhub.com";
        Usuario defaultUser = (Usuario) usuarioRepository.findByLogin(defaultUserLogin);

        if (defaultUser != null) {
            String token = tokenService.gerarToken(defaultUser);
            System.out.println("====================================================");
            System.out.println("DEV - Temporary JWT Token (Expires in 2 hours):");
            System.out.println(token);
            System.out.println("====================================================");
            System.out.println("Default user for token: " + defaultUserLogin);
        } else {
            System.out.println("====================================================");
            System.out.println("DEV - Could not generate token. Default user not found: " + defaultUserLogin);
            System.out.println("Please ensure a user with this login exists in your development database.");
            System.out.println("====================================================");
        }
    }
}
