class Headset {

    static int maxVolume = 10;
    static int minVolume = 0;
    static int currentVolume = 5;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        System.out.println("Headset is ON");
    }

    static void turnOff() {
        isOn = false;
        System.out.println("Headset is OFF");
    }

    static void increaseVolume(int increase) {

        if (isOn) {                         // Check headset is ON
            if (increase > 0) {             // First condition
                if (currentVolume + increase <= maxVolume) {   // Nested if
                    currentVolume = currentVolume + increase;
                    System.out.println("Volume: " + currentVolume);
                } else {
                    System.out.println("Max volume reached");
                }
            }
        } else {
            System.out.println("Headset is OFF. Turn it ON first.");
        }
    }
}