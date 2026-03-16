class MixerExecutor {

    public static void main(String[] args) {

        Mixer.turnOn();
        Mixer.increaseSpeed(2);

        Mixer.increaseSpeed(2);

        Mixer.turnOff();
        Mixer.increaseSpeed(1);
    }
}