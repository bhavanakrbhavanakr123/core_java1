class AC {

    static int maxTemp = 30;
    static int minTemp = 16;
    static int currentTemp = 24;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        System.out.println("AC is ON");
    }

    static void turnOff() {
        isOn = false;
        System.out.println("AC is OFF");
    }

    static void increaseTemp(int increase) {

        if (isOn) {                         // Check AC is ON
            if (increase > 0) {             // First condition
                if (currentTemp + increase <= maxTemp) {   // Nested if
                    currentTemp = currentTemp + increase;
                    System.out.println("Temperature: " + currentTemp);
                } else {
                    System.out.println("Max temperature reached");
                }
            }
        } else {
            System.out.println("AC is OFF. Turn it ON first.");
        }
    }
}