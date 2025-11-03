package service;

import model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AuthService {
    private List<User> users = new ArrayList<>();
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    private User currentUser;
    Scanner sc = new Scanner(System.in);

    public List<User> getUsers(){
        return users;
    }
    public void addUser(User user){
        users.add(user);
    }

    public boolean isExist(String username){
        for(User user : users){
            if(user.getUsername().equals(username)){
                return true;
            }

        }
        return false;
    }
    public static boolean isValidEmail(String email){
        return email != null && email.matches(EMAIL_REGEX);
    }
    public void register(String username, String password, String email, String phoneNumber){
        User user = new User(username, password, email, phoneNumber);
        Scanner sc = new Scanner(System.in);
        user.getId();
        users.add(user);
    }

    public boolean login(String username, String password){
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                currentUser = user;
                return true;
            }
        }
        return false;
    }
    public User getCurrentUser(){

        return currentUser;
    }

    public boolean checkPassword(String newPassword, String confirmNewPassword){
        if(newPassword.equals(confirmNewPassword)){
            return true;
        }else {
            return false;
        }
    }
    public void changePassword(String userId, String newPassword, String confirmNewPassword){
        while (true) {
            System.out.println("Nhap ID: ");
            userId = sc.nextLine();
            if (userId.equals(currentUser.getId())) {
                System.out.println("ID hop le");
                System.out.println("Nhap mat khau moi: ");
                newPassword = sc.nextLine();
                System.out.println("Xac nhan lai mat khau: ");
                while (true){
                    confirmNewPassword = sc.nextLine();
                    if(checkPassword(newPassword, confirmNewPassword)) {
                        System.out.println("Doi mat khau thanh cong: ");
                        break;
                    }else{
                        System.out.println("Khong trung khop voi mat khau moi!!! Yeu cau nhap lai");
                    }
                }
                break;
            } else {
                System.out.println("ID sai!!! Yeu cau nhap lai");
            }
        }
    }

}

