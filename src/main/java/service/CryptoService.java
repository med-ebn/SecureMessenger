package service;

import model.EncryptionResult;

public interface CryptoService {
    EncryptionResult encrypt(String plaintext, String algorithm);
}
