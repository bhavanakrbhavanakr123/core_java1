class Mixer {

    static int maxSpeed = 5;
    static int minSpeed = 0;
    static int currentSpeed = 1;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        System.out.println("Mixer is ON");
    }

    static void turnOff() {
        isOn = false;
        System.out.println("Mixer is OFF");
    }

    static void increaseSpeed(int increase) {

        if (isOn) {                      // Check mixer is ON
            if (increase > 0) {          // First condition
                if (currentSpeed + increase <= maxSpeed) {   // Nested if
                    currentSpeed = currentSpeed + increase;
                    System.out.println("Mixer Speed: " + currentSpeed);
                } else {
                    System.out.println("Max speed reached");
                }
            }
        } else {
            System.out.println("Mixer is OFF. Turn it ON first.");
        }
    }
}