class Universe {

    String galaxies[] = new String[11];
    int index;

    public boolean addGalaxy(String galaxy) {
        boolean isGalaxyAdded = false;

        if (index < galaxies.length) {
            if (galaxy != null && !galaxy.isEmpty()) {
                galaxies[index++] = galaxy;
                isGalaxyAdded = true;
            } else {
                System.out.println(galaxy + " is invalid");
            }
        } else {
            System.out.println("Universe is filled with galaxies");
        }

        return isGalaxyAdded;
    }

    public void getGalaxies() {
        System.out.println("The available galaxies are:");

        for (String galaxy : galaxies) {
            if (galaxy != null) {
                System.out.println(galaxy);
            }
        }
    }
}