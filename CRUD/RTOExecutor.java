class RTOExecutor {

    public static void main(String[] args) {

        RTO rto = new RTO();

        DrivingLicence licence = new DrivingLicence();
        licence.licenceId = 1;
        licence.name = "Asha";
        licence.vehicleType = "Bike";
        licence.address = "Bangalore";
        licence.age = 22;

        boolean added = rto.createLicence(licence);
        System.out.println(added);

        DrivingLicence licenceOne = new DrivingLicence();
        licenceOne.licenceId = 2;
        licenceOne.name = "Ravi";
        licenceOne.vehicleType = "Car";
        licenceOne.address = "Mysore";
        licenceOne.age = 25;

        boolean added1 = rto.createLicence(licenceOne);
        System.out.println(added1);

        DrivingLicence licenceTwo = new DrivingLicence();
        licenceTwo.licenceId = 3;
        licenceTwo.name = "Sneha";
        licenceTwo.vehicleType = "Scooter";
        licenceTwo.address = "Hubli";
        licenceTwo.age = 21;

        boolean added2 = rto.createLicence(licenceTwo);
        System.out.println(added2);

        DrivingLicence licenceThree = new DrivingLicence();
        licenceThree.licenceId = 4;
        licenceThree.name = "Kiran";
        licenceThree.vehicleType = "Bike";
        licenceThree.address = "Tumkur";
        licenceThree.age = 23;

        boolean added3 = rto.createLicence(licenceThree);
        System.out.println(added3);

        DrivingLicence licenceFour = new DrivingLicence();
        licenceFour.licenceId = 5;
        licenceFour.name = "Pooja";
        licenceFour.vehicleType = "Car";
        licenceFour.address = "Davangere";
        licenceFour.age = 26;

        boolean added4 = rto.createLicence(licenceFour);
        System.out.println(added4);

        DrivingLicence licenceFive = new DrivingLicence();
        licenceFive.licenceId = 6;
        licenceFive.name = "Arjun";
        licenceFive.vehicleType = "Bike";
        licenceFive.address = "Belgaum";
        licenceFive.age = 24;

        boolean added5 = rto.createLicence(licenceFive);
        System.out.println(added5);

        DrivingLicence licenceSix = new DrivingLicence();
        licenceSix.licenceId = 7;
        licenceSix.name = "Divya";
        licenceSix.vehicleType = "Scooter";
        licenceSix.address = "Shimoga";
        licenceSix.age = 20;

        boolean added6 = rto.createLicence(licenceSix);
        System.out.println(added6);

        DrivingLicence licenceSeven = new DrivingLicence();
        licenceSeven.licenceId = 8;
        licenceSeven.name = "Rahul";
        licenceSeven.vehicleType = "Car";
        licenceSeven.address = "Udupi";
        licenceSeven.age = 27;

        boolean added7 = rto.createLicence(licenceSeven);
        System.out.println(added7);

        DrivingLicence licenceEight = new DrivingLicence();
        licenceEight.licenceId = 9;
        licenceEight.name = "Meena";
        licenceEight.vehicleType = "Bike";
        licenceEight.address = "Mangalore";
        licenceEight.age = 22;

        boolean added8 = rto.createLicence(licenceEight);
        System.out.println(added8);

        DrivingLicence licenceNine = new DrivingLicence();
        licenceNine.licenceId = 10;
        licenceNine.name = "Suresh";
        licenceNine.vehicleType = "Car";
        licenceNine.address = "Hassan";
        licenceNine.age = 28;

        boolean added9 = rto.createLicence(licenceNine);
        System.out.println(added9);

        DrivingLicence licenceTen = new DrivingLicence();
        licenceTen.licenceId = 11;
        licenceTen.name = "Anita";
        licenceTen.vehicleType = "Scooter";
        licenceTen.address = "Mandya";
        licenceTen.age = 23;

        boolean added10 = rto.createLicence(licenceTen);
        System.out.println(added10);

        DrivingLicence licenceEleven = new DrivingLicence();
        licenceEleven.licenceId = 12;
        licenceEleven.name = "Vijay";
        licenceEleven.vehicleType = "Bike";
        licenceEleven.address = "Chitradurga";
        licenceEleven.age = 24;

        boolean added11 = rto.createLicence(licenceEleven);
        System.out.println(added11);

        DrivingLicence licenceTwelve = new DrivingLicence();
        licenceTwelve.licenceId = 13;
        licenceTwelve.name = "Lakshmi";
        licenceTwelve.vehicleType = "Car";
        licenceTwelve.address = "Bellary";
        licenceTwelve.age = 26;

        boolean added12 = rto.createLicence(licenceTwelve);
        System.out.println(added12);

        rto.getLicences();
    }
}