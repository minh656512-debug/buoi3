package service;

import model.User;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    private List<User> users = new ArrayList<>();
    public void setUsers(List<User> users) {
        this.users = users;
    }


    public User getUserById(String userId){
        for(User user : users){
            if(user.getId().equals(userId)){
                return user;
            }
        }
        return null;

    }

    public List<User> getAllUsers(){
        return users;
    }
}
