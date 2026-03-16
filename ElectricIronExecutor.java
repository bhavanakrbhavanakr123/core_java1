class ElectricIronExecutor {

    public static void main(String[] args) {

        ElectricIron.turnOn();
        ElectricIron.increaseTemp(20);

        ElectricIron.increaseTemp(30);

        ElectricIron.turnOff();
        ElectricIron.increaseTemp(10);
    }
}