class HeadsetExecutor {

    public static void main(String[] args) {

        Headset.turnOn();
        Headset.increaseVolume(2);

        Headset.increaseVolume(3);

        Headset.turnOff();
        Headset.increaseVolume(1);
    }
}