class Laptop {

    static int maxBrightness = 10;
    static int minBrightness = 0;
    static int currentBrightness = 5;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        System.out.println("Laptop is ON");
    }

    static void turnOff() {
        isOn = false;
        System.out.println("Laptop is OFF");
    }

    static void increaseBrightness(int increase) {

        if (isOn) {                          // Check laptop is ON
            if (increase > 0) {              // First condition
                if (currentBrightness + increase <= maxBrightness) { // Nested if
                    currentBrightness = currentBrightness + increase;
                    System.out.println("Brightness: " + currentBrightness);
                } else {
                    System.out.println("Max brightness reached");
                }
            }
        } else {
            System.out.println("Laptop is OFF. Turn it ON first.");
        }
    }
}