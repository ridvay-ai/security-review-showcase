package com.ridvay.showcase;

public class HardcodedSecret {
    // VULNERABILITY: Hardcoded API Key
    private static final String AWS_SECRET_KEY = "AKIAIMNO7YBXOKOXXXXXXXXX";
    
    public void connectToAws() {
        System.out.println("Connecting with key: " + AWS_SECRET_KEY);
    }
}
