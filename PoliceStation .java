class PoliceStation {

String caseNames[] = new String[16];
int index;

public boolean addCase(String caseName) {
        boolean isCaseAdded = false;
        if (index < caseNames.length) {
            if (caseName != null && !caseName.isEmpty()) {
                caseNames[index++] = caseName;
                isCaseAdded = true;
            } else {
                System.out.println(caseName + " is invalid");
            }
        } else {
            System.out.println("PoliceStation is filled with cases");
        }

        return isCaseAdded;
    }
     public void getCases() {
        System.out.println("The available cases are:");
		for (String caseName : caseNames) {
           System.out.println(caseName);
    }
  }
}
