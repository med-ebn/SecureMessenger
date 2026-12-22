package model;

public record AlgorithmInfo(String name, String type, int securityLevel, String demoTimeText,
                            String keyText, String demoCipherText) {
    public AlgorithmInfo {
        if (securityLevel < 1 || securityLevel > 5) throw new IllegalArgumentException("Level must be 1–5");
    }
}
