package q1;


public class SmartSpeaker extends Device {

    @Override
    public void playMusic() {
        System.out.println("Playing music...");
    }

    // TODO:
    // 1. Apply ISP:
    //    - This class should support:
    //         ✔ turnOn / turnOff
    //         ✔ playMusic
    //    - It must NOT support temperature control
    //
    // 2. Apply LSP:
    //    - Ensure no inherited method causes runtime failure
    //
    // 3. Expected:
    //    - Implement correct interface(s)
    //    - Remove UnsupportedOperationException risk
}
