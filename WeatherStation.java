class WeatherStation {

    double temperatureReadings[] = new double[17];
    int index;

    public boolean addTemperature(double temperature) {
        boolean isTemperatureAdded = false;

        if (index < temperatureReadings.length) {
            temperatureReadings[index++] = temperature;
            isTemperatureAdded = true;
        } else {
            System.out.println("WeatherStation is filled with temperature readings");
        }

        return isTemperatureAdded;
    }

    public void getTemperatures() {
        System.out.println("The temperature readings are:");
          for (double temp : temperatureReadings) {
            System.out.println(temp);
            }
        }
    }
