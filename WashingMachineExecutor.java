class WashingMachineExecutor {

    public static void main(String[] args) {

        WashingMachine.turnOn();
        WashingMachine.increaseSpeed(2);

        WashingMachine.increaseSpeed(2);

        WashingMachine.turnOff();
        WashingMachine.increaseSpeed(1);
    }
}