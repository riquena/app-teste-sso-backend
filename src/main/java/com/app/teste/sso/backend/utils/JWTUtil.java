package com.app.teste.sso.backend.utils;

import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.stereotype.Component;

import com.nimbusds.jose.jwk.source.ImmutableSecret;
import javax.crypto.spec.SecretKeySpec;
import java.time.Instant;

@Component
public class JWTUtil {

	public String generateJWT(String user) {
        // Chave secreta de pelo menos 32 caracteres (256 bits)
        String secret = "minha-chave-secreta-256bits-minha-chave-secreta-256bits";
        SecretKeySpec secretKey = new SecretKeySpec(secret.getBytes(), "HmacSHA256");
        JwtEncoder encoder = new NimbusJwtEncoder(new ImmutableSecret<>(secretKey));

        JwtClaimsSet claims = JwtClaimsSet.builder()
            .issuer("app-teste-sso.com")
            .subject(user)
            .issuedAt(Instant.now())
            .expiresAt(Instant.now().plusSeconds(3600))
            .claim("role", "USER")
            .build();

        String jwt = encoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
        return jwt;
	}
}
