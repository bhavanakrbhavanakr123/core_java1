class DigitalZoneExecutor {

public static void main(String[] args) {
DigitalZone ref = new DigitalZone();
        boolean added = ref.addLaptopBrand("Dell");
        System.out.println(added);

        added = ref.addLaptopBrand("HP");
        System.out.println(added);

        added = ref.addLaptopBrand("Lenovo");
        System.out.println(added);

        added = ref.addLaptopBrand("Asus");
        System.out.println(added);

        added = ref.addLaptopBrand("Acer");
        System.out.println(added);

        added = ref.addLaptopBrand("Apple");
        System.out.println(added);

        ref.getLaptopBrands();
    }
}