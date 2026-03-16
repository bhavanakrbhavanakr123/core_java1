class ElectricIron {

    static int maxTemp = 200;
    static int minTemp = 100;
    static int currentTemp = 120;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        System.out.println("Electric Iron is ON");
    }

    static void turnOff() {
        isOn = false;
        System.out.println("Electric Iron is OFF");
    }

    static void increaseTemp(int increase) {

        if (isOn) {                       // Check iron is ON
            if (increase > 0) {           // First condition
                if (currentTemp + increase <= maxTemp) {   // Nested if
                    currentTemp = currentTemp + increase;
                    System.out.println("Temperature: " + currentTemp);
                } else {
                    System.out.println("Max temperature reached");
                }
            }
        } else {
            System.out.println("Electric Iron is OFF. Turn it ON first.");
        }
    }
}