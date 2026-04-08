class WebSiteExecutor {

public static void main(String[] args) {
WebSite web = new WebSite();
       UserAccount acc = new UserAccount();
        acc.userId = 1;
        acc.userName = "bhavana";
        acc.email = "bhavana@gmail.com";
        acc.password = "1234";
        acc.role = "Admin";
        System.out.println(web.createAccount(acc));

        UserAccount accOne = new UserAccount();
        accOne.userId = 2;
        accOne.userName = "ravi";
        accOne.email = "ravi@gmail.com";
        accOne.password = "abcd";
        accOne.role = "User";
        System.out.println(web.createAccount(accOne));

        UserAccount accTwo = new UserAccount();
        accTwo.userId = 3;
        accTwo.userName = "sneha";
        accTwo.email = "sneha@gmail.com";
        accTwo.password = "pass";
        accTwo.role = "User";
        System.out.println(web.createAccount(accTwo));

        UserAccount accThree = new UserAccount();
        accThree.userId = 4;
        accThree.userName = "kiran";
        accThree.email = "kiran@gmail.com";
        accThree.password = "1111";
        accThree.role = "Manager";
        System.out.println(web.createAccount(accThree));

        UserAccount accFour = new UserAccount();
        accFour.userId = 5;
        accFour.userName = "pooja";
        accFour.email = "pooja@gmail.com";
        accFour.password = "2222";
        accFour.role = "User";
        System.out.println(web.createAccount(accFour));

        UserAccount accFive = new UserAccount();
        accFive.userId = 6;
        accFive.userName = "arjun";
        accFive.email = "arjun@gmail.com";
        accFive.password = "3333";
        accFive.role = "Admin";
        System.out.println(web.createAccount(accFive));

        UserAccount accSix = new UserAccount();
        accSix.userId = 7;
        accSix.userName = "divya";
        accSix.email = "divya@gmail.com";
        accSix.password = "4444";
        accSix.role = "User";
        System.out.println(web.createAccount(accSix));

        UserAccount accSeven = new UserAccount();
        accSeven.userId = 8;
        accSeven.userName = "rahul";
        accSeven.email = "rahul@gmail.com";
        accSeven.password = "5555";
        accSeven.role = "User";
        System.out.println(web.createAccount(accSeven));

        web.getAccounts();
    }
}