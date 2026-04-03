class Trip {

    String places[] = new String[13];
    int index;

    public boolean addPlace(String place) {
        boolean isPlaceAdded = false;

        if (index < places.length) {
            if (place != null && !place.isEmpty()) {
                places[index++] = place;
                isPlaceAdded = true;
            } else {
                System.out.println(place + " is invalid");
            }
        } else {
            System.out.println("Trip is filled with places");
        }

        return isPlaceAdded;
    }

    public void getPlaces() {
        System.out.println("The available places are:");

        for (String place : places) {
          System.out.println(place);
            }
        }
    }
