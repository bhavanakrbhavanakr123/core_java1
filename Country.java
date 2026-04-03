class Country {

String states[] = new String[29];
int index;

   public boolean addState(String state) {
    boolean isStateAdded = false;
     if (index < states.length) {
        if (state != null && !state.isEmpty()) {
           states[index++] = state;
           isStateAdded = true;
       } else {
            System.out.println(state + " is invalid");
            }
        } else {
            System.out.println("Country is filled with states");
        }

        return isStateAdded;
    }
	public void getStates() {
        System.out.println("The available states are:");
         for (String state : states) {
            if (state != null) {
                System.out.println(state);
     }
   }
 }
}