package com.tight;

public class userManager {

    private DbManager dbManager = new DbManager();

    public String userName (){
        return dbManager.getUserName();

    };

}
