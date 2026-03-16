class ElectricKettleExecutor {

    public static void main(String[] args) {

        ElectricKettle.turnOn();
        ElectricKettle.increaseTemp(20);

        ElectricKettle.increaseTemp(20);

        ElectricKettle.turnOff();
        ElectricKettle.increaseTemp(10);
    }
}