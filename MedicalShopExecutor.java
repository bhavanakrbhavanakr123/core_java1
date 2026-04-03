class MedicalShopExecutor {

public static void main(String[] args) {
MedicalShop ref = new MedicalShop();
        boolean added = ref.addMedicine("Paracetamol");
        System.out.println(added);

        added = ref.addMedicine("Ibuprofen");
        System.out.println(added);

        added = ref.addMedicine("Amoxicillin");
        System.out.println(added);

        added = ref.addMedicine("Cough Syrup");
        System.out.println(added);

        added = ref.addMedicine("Vitamin C");
        System.out.println(added);

        added = ref.addMedicine("Aspirin");
        System.out.println(added);

        added = ref.addMedicine("Antacid");
        System.out.println(added);

        added = ref.addMedicine("Insulin");
        System.out.println(added);

        added = ref.addMedicine("Cetirizine");
        System.out.println(added);

        added = ref.addMedicine("ORS");
        System.out.println(added);

        ref.getMedicines();
    }
}