package com.loose;

public class UserManager {
  private DataBaseSvc dataBasesvc;


    public UserManager(DataBaseSvc dataBasesvc) {
        this.dataBasesvc = dataBasesvc;
    }

    public String printName() {
        return dataBasesvc.userName();
    }
}
