package service;

import java.util.List;
import model.AlgorithmInfo;
import model.EncryptionResult;

/** Lookup only. Does not transform, transmit or store the user's input. */
public final class DemoCryptoService implements CryptoService {
    public static final String SAMPLE = "Meet at the lab on Sunday.";
    private static final List<AlgorithmInfo> EXAMPLES = List.of(
        new AlgorithmInfo("Caesar", "Classical · substitution", 1, "0.01 ms", "shift = 3", "Phhw dw wkh odb rq Vxqgdb."),
        new AlgorithmInfo("Vigenère", "Classical · polyalphabetic", 1, "0.02 ms", "KEY", "Wiir ky xlo vkl yr Ccxhky."),
        new AlgorithmInfo("ChaCha20", "Symmetric · stream", 4, "0.4 ms", "256 bit · ECDH", "7e1c90b3a4f2d805c61b9e37"),
        new AlgorithmInfo("AES-256", "Symmetric · block", 5, "0.7 ms", "256 bit · ECDH", "b41d7e02a9c5f83310de6b97"),
        new AlgorithmInfo("RSA-2048", "Asymmetric", 5, "3.2 ms", "public 2048 bit", "5c9a02e7f1b3d48a6e0c71d2"),
        new AlgorithmInfo("ECC", "Elliptic curve", 5, "1.1 ms", "P-256", "a03fe7c14b92d6850d1e3a7c")
    );

    public static List<String> names() {
        return EXAMPLES.stream().map(AlgorithmInfo::name).toList();
    }

    @Override
    public EncryptionResult encrypt(String plaintext, String algorithm) {
        AlgorithmInfo info = EXAMPLES.stream().filter(i -> i.name().equals(algorithm))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("Unknown algorithm: " + algorithm));
        return new EncryptionResult(SAMPLE, info);
    }
}
