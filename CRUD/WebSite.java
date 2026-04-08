class WebSite {

UserAccount accounts[] = new UserAccount[8];
int index;

 public boolean createAccount(UserAccount account) {
      boolean isAdded = false;
      boolean isIdValid = false;
      boolean isNameValid = false;
      boolean isEmailValid = false;
      boolean isPasswordValid = false;
      boolean isRoleValid = false;

        if (account.userId > 0) {
            isIdValid = true;
        } else {
            System.out.println(account.userId + " not valid");
        }

        if (account.userName != null && !account.userName.isEmpty()) {
            isNameValid = true;
        } else {
            System.out.println(account.userName + " not valid");
        }

        if (account.email != null && account.email.contains("@")) {
            isEmailValid = true;
        } else {
            System.out.println(account.email + " not valid");
        }

        if (account.password != null && account.password.length() >= 4) {
            isPasswordValid = true;
        } else {
            System.out.println(account.password + " not valid");
        }

        if (account.role != null && !account.role.isEmpty()) {
            isRoleValid = true;
        } else {
            System.out.println(account.role + " not valid");
        }

        if (isIdValid && isNameValid && isEmailValid && isPasswordValid && isRoleValid) {
            accounts[index++] = account;
            isAdded = true;
        }

        return isAdded;
    }

    public void getAccounts() {
       System.out.println("Invoked getAccounts");
        for (UserAccount acc : accounts) {
           System.out.println("User Id: " + acc.userId);
           System.out.println("User Name: " + acc.userName);
           System.out.println("Email: " + acc.email);
           System.out.println("Role: " + acc.role);
           System.out.println("----------------------");
            }
        }
    }
