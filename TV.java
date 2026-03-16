class TV {

    static int maxVolume = 10;
    static int minVolume = 0;
    static int currentVolume = 5;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        System.out.println("TV is ON");
    }

    static void turnOff() {
        isOn = false;
        System.out.println("TV is OFF");
    }

    static void increaseVolume(int increase) {

        if (isOn) {                         // Check TV is ON
            if (increase > 0) {             // First condition
                if (currentVolume + increase <= maxVolume) {   // Nested if
                    currentVolume = currentVolume + increase;
                    System.out.println("Volume: " + currentVolume);
                } else {
                    System.out.println("Max volume reached");
                }
            }
        } else {
            System.out.println("TV is OFF. Turn it ON first.");
        }
    }
}