package com.payflow.merchant_service.util;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.UUID;

public final class KeyGeneratorUtil {

    private static final SecureRandom RANDOM = new SecureRandom();

    private KeyGeneratorUtil() {
    }

    public static String generateMerchantId() {
        return UUID.randomUUID().toString();
    }

    public static String generateApiKey() {
        return "pk_" + UUID.randomUUID().toString().replace("-", "");
    }

    public static String generateSecretKey() {

        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);

        return "sk_" + Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }

}