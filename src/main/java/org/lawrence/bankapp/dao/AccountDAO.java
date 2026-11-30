package org.lawrence.bankapp.dao;

public class AccountDAO {
    public boolean register(String username, String password, String FullName){
        String sql = "INSERT INTO accounts(username, password, full_name, balance)VALUES(?,?,?,0)";
        return true;
    }
}
