class Hungama {

    String showNames[] = new String[14];
    int index;

    public boolean addShow(String show) {
        boolean isShowAdded = false;

        if (index < showNames.length) {
            if (show != null && !show.isEmpty()) {
                showNames[index++] = show;
                isShowAdded = true;
            } else {
                System.out.println(show + " is invalid");
            }
        } else {
            System.out.println("Hungama is filled with shows");
        }

        return isShowAdded;
    }

    public void getShows() {
        System.out.println("The available shows are:");

        for (String show : showNames) {
            if (show != null) {
                System.out.println(show);
            }
        }
    }
}