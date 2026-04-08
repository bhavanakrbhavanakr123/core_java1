class RTO {

DrivingLicence licences[] = new DrivingLicence[13];
int index;

    public boolean createLicence(DrivingLicence licence) {

        boolean isAdded = false;
        boolean isIdValid = false;
        boolean isNameValid = false;
        boolean isVehicleValid = false;
        boolean isAddressValid = false;
        boolean isAgeValid = false;

        if (licence.licenceId > 0) {
            isIdValid = true;
        } else {
            System.out.println(licence.licenceId + " not valid");
        }

        if (licence.name != null && !licence.name.isEmpty()) {
            isNameValid = true;
        } else {
            System.out.println(licence.name + " not valid");
        }

        if (licence.vehicleType != null && !licence.vehicleType.isEmpty()) {
            isVehicleValid = true;
        } else {
            System.out.println(licence.vehicleType + " not valid");
        }

        if (licence.address != null && !licence.address.isEmpty()) {
            isAddressValid = true;
        } else {
            System.out.println(licence.address + " not valid");
        }

        if (licence.age >= 18) {
            isAgeValid = true;
        } else {
            System.out.println(licence.age + " not valid");
        }

        if (isIdValid && isNameValid && isVehicleValid && isAddressValid && isAgeValid) {
            licences[index++] = licence;
            isAdded = true;
        }

        return isAdded;
    }

    public void getLicences() {
        System.out.println("Invoked getLicences");
        for (DrivingLicence licence : licences) {
            System.out.println("Licence Id: " + licence.licenceId);
            System.out.println("Name: " + licence.name);
            System.out.println("Vehicle Type: " + licence.vehicleType);
            System.out.println("Address: " + licence.address);
            System.out.println("Age: " + licence.age);
            System.out.println("----------------------");
            }
        }
    }
