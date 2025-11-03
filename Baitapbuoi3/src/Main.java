import model.User;
import service.AuthService;
import service.UserService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AuthService authService = new AuthService();
        UserService userService = new UserService();
        User user1 = new User("Trung", "123456", "trung@gmail.com", "0987654");
        User user2 = new User("Hoang", "1234567", "hoang@gmail.com", "012345");
        User user3 = new User("Duc", "1234567", "duc@gmail.com", "09876");
        User user4 = new User("Trong", "1234568", "trong@gmail.com", "098765");
        User user5 = new User("Cuong", "12345679", "cuong@gmail.com", "0987498");



        System.out.println(user1);
        System.out.println(user2);
        System.out.println(user3);
        System.out.println(user4);
        System.out.println(user5);
        authService.addUser(user1);
        authService.addUser(user2);
        authService.addUser(user3);
        authService.addUser(user4);
        authService.addUser(user5);



        userService.setUsers(authService.getUsers());

        Scanner sc = new Scanner(System.in);

        System.out.println("--- Menu Auth ---\n" +
                "1. Login\n" +
                "2. Register\n" +
                "3. Exit");
        String choice = sc.nextLine();
        switch (choice) {
            case "2":
                String username = "";
                while (true) {
                    System.out.print("Ten dang nhap: ");
                    username = sc.nextLine();
                    if (!authService.isExist(username)) {
                        System.out.println("Ten hop le");
                        break;
                    } else {
                        System.out.println("Ten da ton tai!!! Yeu cau nhap lai");

                    }
                }
                System.out.print("Mat Khau: ");
                String password = sc.nextLine();
                String email = "";
                while (true) {
                    System.out.print("Email: ");
                    email = sc.nextLine();
                    if(authService.isValidEmail(email)){
                        System.out.println("Email hop le");
                        break;
                    }else{
                        System.out.println("Email khong hop le");
                    }
                }
                System.out.print("SDT: ");
                String phoneNumber = sc.nextLine();
                System.out.println(("Dang ky thanh cong"));
                System.out.println(("Dang nhap"));

                authService.register(username, password, email, phoneNumber);


            case "1":
                while (true) {
                    System.out.print("Ten dang nhap: ");
                    String loginName = sc.nextLine();
                    System.out.print("Mat khau: ");
                    String loginPass = sc.nextLine();
                    if (authService.login(loginName, loginPass)) {
                        System.out.println("Dang nhap thanh cong");
                        System.out.println("--- Menu User ---\n" +
                                "1. Get user by id\n" +
                                "2. Get all user\n" +
                                "3. Change password");
                        String luachon = sc.nextLine();
                        switch (luachon) {
                            case "1":
                                System.out.println("Nhap ID can tim: ");
                                String id = sc.nextLine();
                                User foundUser = userService.getUserById(id);
                                if(foundUser != null){
                                    System.out.println("Thong tin nguoi dung tim thay:");
                                    System.out.println(foundUser);
                                }
                                else{
                                    System.out.println("Khong tim thay user cua ID");
                                }
                                break;
                            case "2":
                                for(User u : userService.getAllUsers()){
                                    System.out.println(u);
                                };
                                break;
                            case "3":
                                String userId = "";
                                String newPassword = "";
                                String confirmNewPassword = "";
                                authService.changePassword(userId, newPassword, confirmNewPassword);
                                break;
                            default:
                                System.out.println("Loi");
                        }



                        break;
                    } else {
                        System.out.println("Sai ten dang nhap hoac mat khau!!! Yeu cau nhap lai");
                    }

                }
                break;

            case "3":
                break;
            default:
                System.out.println("Loi");
        }

    }
}
