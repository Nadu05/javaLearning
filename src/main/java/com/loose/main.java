package com.loose;

public class main {
    public static void main(String[] args) {
        DataBaseSvc dataBaseNadu = new DataBaseNadu();
        UserManager userManager = new UserManager(dataBaseNadu);
        System.out.print(userManager.printName());

        DatabaseMongo databaseMongo = new DatabaseMongo();
        UserManager userManagermongo = new UserManager(databaseMongo);
        System.out.print(userManagermongo.printName());


    }
}
