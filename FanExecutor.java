class FanExecutor {

    public static void main(String[] args) {

        Fan.turnOn();
        Fan.increaseSpeed(2);

        Fan.increaseSpeed(3);

        Fan.turnOff();
        Fan.increaseSpeed(1);
    }
}