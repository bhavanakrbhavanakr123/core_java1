class WeatherStationExecutor {

    public static void main(String[] args) {

        WeatherStation ref = new WeatherStation();

        boolean added = ref.addTemperature(30.5);
        System.out.println(added);

        added = ref.addTemperature(31.2);
        System.out.println(added);

        added = ref.addTemperature(29.8);
        System.out.println(added);

        added = ref.addTemperature(28.6);
        System.out.println(added);

        added = ref.addTemperature(27.4);
        System.out.println(added);

        added = ref.addTemperature(32.1);
        System.out.println(added);

        added = ref.addTemperature(33.0);
        System.out.println(added);

        added = ref.addTemperature(34.2);
        System.out.println(added);

        added = ref.addTemperature(35.5);
        System.out.println(added);

        added = ref.addTemperature(36.1);
        System.out.println(added);

        added = ref.addTemperature(37.3);
        System.out.println(added);

        added = ref.addTemperature(38.0);
        System.out.println(added);

        added = ref.addTemperature(39.5);
        System.out.println(added);

        added = ref.addTemperature(40.2);
        System.out.println(added);

        added = ref.addTemperature(41.0);
        System.out.println(added);

        added = ref.addTemperature(42.3);
        System.out.println(added);

        added = ref.addTemperature(43.1);
        System.out.println(added);

        ref.getTemperatures();
    }
}