      package com.gnanu.spar.encoder;

import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class SparPasswordEncoder implements PasswordEncoder {
    
    private static final Logger logger = LoggerFactory.getLogger(SparPasswordEncoder.class);
    private final int rotationDigit;
    
    public SparPasswordEncoder() {
        this.rotationDigit = 3;
    }
    
    public SparPasswordEncoder(int rotationDigit) {
        this.rotationDigit = rotationDigit;
    }
    
    @Override
    public String encode(String password) {
        StringBuilder encoded = new StringBuilder();
        StringBuilder asciiValues = new StringBuilder();
        StringBuilder rotatedValues = new StringBuilder();
        
        for (char c : password.toCharArray()) {
            int ascii = (int) c;
            int rotated = ascii + rotationDigit;
            
            asciiValues.append(ascii).append(",");
            rotatedValues.append(rotated).append(",");
            encoded.append(rotated).append("-");
        }
        
        String result = encoded.length() > 0 ? encoded.substring(0, encoded.length() - 1) : "";
        
        logger.info("ENCODE - Password: [HIDDEN], ASCII: [{}], Rotated: [{}], Final: {}", 
                   asciiValues.length() > 0 ? asciiValues.substring(0, asciiValues.length() - 1) : "",
                   rotatedValues.length() > 0 ? rotatedValues.substring(0, rotatedValues.length() - 1) : "",
                   result);
        
        // Don't store ASCII values in database - they are calculated dynamically
        
        return result;
    }
    
    @Override
    public boolean verify(String password, String encodedPassword) {
        String newEncoded = encode(password);
        boolean isValid = newEncoded.equals(encodedPassword);
        
        logger.info("VERIFY - Password: [HIDDEN], Expected: {}, Generated: {}, Valid: {}", 
                   encodedPassword, newEncoded, isValid);
        
        return isValid;
    }
}