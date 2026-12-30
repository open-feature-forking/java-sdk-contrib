package dev.openfeature.contrib.providers.flagd.tck;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

class CiProofTest {

    @Test
    void failsOnPurpose() {
        fail("CI proof: this failure is intended");
    }
}
