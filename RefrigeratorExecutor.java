class RefrigeratorExecutor {

    public static void main(String[] args) {

        Refrigerator.turnOn();
        Refrigerator.decreaseTemp(2);

        Refrigerator.decreaseTemp(2);

        Refrigerator.turnOff();
        Refrigerator.decreaseTemp(1);
    }
}