package com.forumhub.api.infra.validation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.util.stream.Collectors;

/**
 * Classe para validar se os endpoints estão configurados corretamente
 */
@Configuration
public class EndpointValidator {

    @Autowired
    private RequestMappingHandlerMapping handlerMapping;

    @Bean
    @Profile("!test") // Não executar em ambiente de teste
    public CommandLineRunner validateEndpoints() {
        return args -> {
            System.out.println("\n===== VALIDAÇÃO DE ENDPOINTS =====");

            // Obter todos os endpoints registrados
            var endpoints = handlerMapping.getHandlerMethods().keySet().stream()
                    .map(RequestMappingInfo::toString)
                    .collect(Collectors.toList());

            // Verificar endpoints específicos
            boolean authEndpointFound = endpoints.stream()
                    .anyMatch(e -> e.contains("/auth") && e.contains("POST"));

            boolean topicosPostEndpointFound = endpoints.stream()
                    .anyMatch(e -> e.contains("/topicos") && e.contains("POST"));

            boolean topicosGetEndpointFound = endpoints.stream()
                    .anyMatch(e -> e.contains("/topicos") && e.contains("GET"));

            System.out.println("POST /auth disponível: " + authEndpointFound);
            System.out.println("POST /topicos disponível: " + topicosPostEndpointFound);
            System.out.println("GET /topicos disponível: " + topicosGetEndpointFound);

            if (!authEndpointFound || !topicosPostEndpointFound || !topicosGetEndpointFound) {
                System.out.println("AVISO: Alguns endpoints necessários não foram encontrados!");
            } else {
                System.out.println("Todos os endpoints principais estão configurados corretamente!");
            }

            System.out.println("\nPara testar no Insomnia ou Postman:");
            System.out.println("1. Autenticação (sem token):");
            System.out.println("   POST http://localhost:8080/auth");
            System.out.println("   Content-Type: application/json");
            System.out.println("   Body: {\"login\": \"testeuser@forumhub.com\", \"senha\": \"123456\"}");

            System.out.println("\n2. Listar tópicos (sem token):");
            System.out.println("   GET http://localhost:8080/topicos");

            System.out.println("\n3. Criar tópico (com token):");
            System.out.println("   POST http://localhost:8080/topicos");
            System.out.println("   Authorization: Bearer {token obtido na autenticação}");
            System.out.println("   Content-Type: application/json");
            System.out.println("   Body: {\"titulo\": \"Novo Tópico\", \"mensagem\": \"Conteúdo do tópico\", \"curso\": \"Spring Boot\"}");

            System.out.println("=====================================\n");
        };
    }
}

