class Course {

    String technologyNames[] = new String[15];
    int index;

    public boolean addTechnology(String technology) {
        boolean isTechnologyAdded = false;

        if (index < technologyNames.length) {
            if (technology != null && !technology.isEmpty()) {
                technologyNames[index++] = technology;
                isTechnologyAdded = true;
            } else {
                System.out.println(technology + " is invalid");
            }
        } else {
            System.out.println("Course is filled with technologies");
        }

        return isTechnologyAdded;
    }

    public void getTechnologies() {
        System.out.println("The available technologies are:");

        for (String technology : technologyNames) {
            if (technology != null) {
                System.out.println(technology);
            }
        }
    }
}