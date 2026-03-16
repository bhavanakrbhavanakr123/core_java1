class Fan {

    static int maxSpeed = 5;
    static int minSpeed = 0;
    static int currentSpeed = 0;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        System.out.println("Fan is ON");
    }

    static void turnOff() {
        isOn = false;
        currentSpeed = 0;
        System.out.println("Fan is OFF");
    }

    static void increaseSpeed(int increase) {

        if (isOn) {                        // Check fan is ON
            if (increase > 0) {            // First condition
                if (currentSpeed + increase <= maxSpeed) {   // Nested if
                    currentSpeed = currentSpeed + increase;
                    System.out.println("Fan Speed: " + currentSpeed);
                } else {
                    System.out.println("Max speed reached");
                }
            }
        } else {
            System.out.println("Fan is OFF. Turn it ON first.");
        }
    }
}