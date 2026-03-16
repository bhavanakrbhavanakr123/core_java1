class BulbExecutor {

    public static void main(String[] args) {

        Bulb.turnOn();
        Bulb.increaseBrightness(2);

        Bulb.increaseBrightness(3);

        Bulb.turnOff();
        Bulb.increaseBrightness(1);
    }
}