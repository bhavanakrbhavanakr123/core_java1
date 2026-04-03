class ShowRoom {

    String managerNames[] = new String[8];
    int index;

    public boolean addManager(String manager) {
        boolean isManagerAdded = false;

        if (index < managerNames.length) {
            if (manager != null && !manager.isEmpty()) {
                managerNames[index++] = manager;
                isManagerAdded = true;
            } else {
                System.out.println(manager + " is invalid");
            }
        } else {
            System.out.println("ShowRoom is filled with managers");
        }

        return isManagerAdded;
    }

    public void getManagers() {
        System.out.println("The available managers are:");

        for (String manager : managerNames) {
            if (manager != null) {
                System.out.println(manager);
            }
        }
    }
}