/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bank;

/**
 *
 * @author Zainab
 */
public class User {
    private String id;
    private String name;
    private String email;

    public User(String id, String name, String email) {
        if (id == null || name == null) throw new IllegalArgumentException("Null field");
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
}
