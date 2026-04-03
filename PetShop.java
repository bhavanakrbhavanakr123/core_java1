class PetShop {

    String accessories[] = new String[16];
    int index;

    public boolean addAccessory(String accessory) {
        boolean isAccessoryAdded = false;

        if (index < accessories.length) {
            if (accessory != null && !accessory.isEmpty()) {
                accessories[index++] = accessory;
                isAccessoryAdded = true;
            } else {
                System.out.println(accessory + " is invalid");
            }
        } else {
            System.out.println("PetShop is filled with accessories");
        }

        return isAccessoryAdded;
    }

    public void getAccessories() {
        System.out.println("The available accessories are:");
          for (String accessory : accessories) {
            System.out.println(accessory);
            }
        }
    }
