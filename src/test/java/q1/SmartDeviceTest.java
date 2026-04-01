package q1;

import q1.*;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class SmartDeviceTest {

    @Test
    void light_test() {
        SmartLight light = new SmartLight();
        assertDoesNotThrow(light::turnOn);
        assertFalse(light instanceof MusicPlayable);
    }

    @Test
    void speaker_test() {
        SmartSpeaker s = new SmartSpeaker();
        assertTrue(s instanceof MusicPlayable);
    }



    @Test
    void no_exception_test() {
        SmartSpeaker s = new SmartSpeaker();
        assertDoesNotThrow(s::turnOn);
    }
    @Test
    void controller_methods_should_use_specific_interfaces_only() {
        Method[] methods = SmartHomeController.class.getDeclaredMethods();

        boolean valid = Arrays.stream(methods).allMatch(method -> {
            Class<?>[] params = method.getParameterTypes();

            // Each method should have exactly one parameter
            if (params.length != 1) return false;

            Class<?> paramType = params[0];

            // Controller methods must depend ONLY on small interfaces
            return paramType == Switchable.class
                    || paramType == MusicPlayable.class;
        });

        assertTrue(valid,
                "Controller methods must depend only on segregated interfaces (ISP)");
    }
}
