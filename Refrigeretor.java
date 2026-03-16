class Refrigerator {

    static int maxTemp = 10;
    static int minTemp = 1;
    static int currentTemp = 5;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        System.out.println("Refrigerator is ON");
    }

    static void turnOff() {
        isOn = false;
        System.out.println("Refrigerator is OFF");
    }

    static void decreaseTemp(int decrease) {

        if (isOn) {                         // Check refrigerator is ON
            if (decrease > 0) {             // First condition
                if (currentTemp - decrease >= minTemp) {   // Nested if
                    currentTemp = currentTemp - decrease;
                    System.out.println("Temperature: " + currentTemp);
                } else {
                    System.out.println("Minimum temperature reached");
                }
            }
        } else {
            System.out.println("Refrigerator is OFF. Turn it ON first.");
        }
    }
}