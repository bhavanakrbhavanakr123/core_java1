class TV1 {

    static boolean isConnected;
    static int currentVolume;
    static int maxVolume = 7;
    static int minVolume = 0;

    static void onOrOff() {
        System.out.println("onOrOff started");

        if (isConnected == false) {
            isConnected = true;
            System.out.println("TV is ON");
        } else if (isConnected == true) {
            isConnected = false;
            System.out.println("TV is OFF");
        }

        System.out.println("onOrOff ended");
    }

    static void increaseVolume() {

        if (isConnected) {

            if (currentVolume < maxVolume) {
                currentVolume = currentVolume + 1;
                System.out.println("The current volume is " + currentVolume);
            } else {
                System.out.println("Volume is already at maximum");
            }

        } else {
            System.out.println("First switch ON the TV");
        }
    }
}
 
 