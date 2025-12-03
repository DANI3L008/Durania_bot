package com.duran.ia.util;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Hex;

import java.security.MessageDigest;

public class MetaSignatureVerifier {

    private static final String HMAC_SHA256 = "HmacSHA256";

    public static boolean verify(String appSecret, String payload, String headerSignature) {
        if (appSecret == null || appSecret.isBlank()) return true; // dev-mode: skip
        if (headerSignature == null || headerSignature.isBlank()) return false;

        String sig = headerSignature;
        if (sig.startsWith("sha256=")) sig = sig.substring(7);

        try {
            Mac mac = Mac.getInstance(HMAC_SHA256);
            mac.init(new SecretKeySpec(appSecret.getBytes("UTF-8"), HMAC_SHA256));
            byte[] digest = mac.doFinal(payload.getBytes("UTF-8"));
            String computed = Hex.encodeHexString(digest);
            return MessageDigest.isEqual(computed.getBytes("UTF-8"), sig.getBytes("UTF-8"));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
