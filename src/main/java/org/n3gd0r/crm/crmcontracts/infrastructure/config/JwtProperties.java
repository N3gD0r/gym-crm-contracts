package org.n3gd0r.crm.crmcontracts.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.time.Duration;

@ConfigurationProperties("gym.security.jwt")
public record JwtProperties(
        @DefaultValue("HmacSHA256") String algorithm,
        @DefaultValue("32") int keyBytesLength,
        @DefaultValue("10000") int purgeThreshold,
        String secret,
        @DefaultValue("role") String role,
        @DefaultValue("1h") Duration expiration,
        @DefaultValue("gym-crm") String issuer) {
}
