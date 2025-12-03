package org.example;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestMain {

    @Test
    public void testFindTESTInString() {
        Assertions.assertEquals("S", Main.findTESTInString("asdasd"));
        Assertions.assertEquals("1", Main.findTESTInString("asdTasd"));
        Assertions.assertEquals("2", Main.findTESTInString("TEasdasd"));
        Assertions.assertEquals("2", Main.findTESTInString("TEasdasdTE"));
        Assertions.assertEquals("3", Main.findTESTInString("TESasdasdTE"));
        Assertions.assertEquals("3", Main.findTESTInString("TEasdasdTES"));
        Assertions.assertEquals("F", Main.findTESTInString("TESasTdasdTEST"));
        Assertions.assertEquals("F", Main.findTESTInString("asdasdTESTasdasd"));
    }
}
