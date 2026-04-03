class DigitalZone {

String laptopBrandNames[] = new String[6];
int index;

public boolean addLaptopBrand(String brand) {
        boolean isBrandAdded = false;
        if (index < laptopBrandNames.length) {
            if (brand != null && !brand.isEmpty()) {
                laptopBrandNames[index++] = brand;
                isBrandAdded = true;
            } else {
                System.out.println(brand + " is invalid");
            }
        } else {
            System.out.println("DigitalZone is filled with laptop brands");
        }

        return isBrandAdded;
    }
      public void getLaptopBrands() {
        System.out.println("The available laptop brands are:");
        for (String brand : laptopBrandNames) {
           System.out.println(brand);
      }
   }
}
