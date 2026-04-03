class MedicalShop {

    String medicineNames[] = new String[10];
    int index;

    public boolean addMedicine(String medicine) {
        boolean isMedicineAdded = false;

        if (index < medicineNames.length) {
            if (medicine != null && !medicine.isEmpty()) {
                medicineNames[index++] = medicine;
                isMedicineAdded = true;
            } else {
                System.out.println(medicine + " is invalid");
            }
        } else {
            System.out.println("MedicalShop is filled with medicines");
        }

        return isMedicineAdded;
    }

    public void getMedicines() {
        System.out.println("The available medicines are:");

        for (String medicine : medicineNames) {
            if (medicine != null) {
                System.out.println(medicine);
            }
        }
    }
}