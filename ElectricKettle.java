class ElectricKettle {

    static int maxTemp = 100;
    static int minTemp = 30;
    static int currentTemp = 50;
    static boolean isOn = false;

    static void turnOn() {
        isOn = true;
        System.out.println("Electric Kettle is ON");
    }

    static void turnOff() {
        isOn = false;
        System.out.println("Electric Kettle is OFF");
    }

    static void increaseTemp(int increase) {

        if (isOn) {                      
            if (increase > 0) {           
                if (currentTemp + increase <= maxTemp) {   
                    currentTemp = currentTemp + increase;
                    System.out.println("Temperature: " + currentTemp);
                } else {
                    System.out.println("Max temperature reached");
                }
            }
        } else {
            System.out.println("Electric Kettle is OFF. Turn it ON first.");
        }
    }
}