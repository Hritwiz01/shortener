package com.Hritwiz.Shortner.util;
import java.util.Random;
public class ShortCodeGenerator {
    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    public static String generateCode() {

        Random random = new Random();
        StringBuilder code = new StringBuilder();

        for(int i=0;i<6;i++){
            code.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }

        return code.toString();
    }
}
