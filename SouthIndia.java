class SouthIndia {

    String airportNames[] = new String[9];
    int index;

    public boolean addAirport(String airport) {
        boolean isAirportAdded = false;

        if (index < airportNames.length) {
            if (airport != null && !airport.isEmpty()) {
                airportNames[index++] = airport;
                isAirportAdded = true;
            } else {
                System.out.println(airport + " is invalid");
            }
        } else {
            System.out.println("SouthIndia is filled with airports");
        }

        return isAirportAdded;
    }

    public void getAirports() {
        System.out.println("The available airports are:");

        for (String airport : airportNames) {
            if (airport != null) {
                System.out.println(airport);
            }
        }
    }
}