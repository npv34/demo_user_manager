package src;

import src.entities.User;

public class UserManager {
    public User[] listUser;
    public int size;
    public int index;

    public UserManager(){}

    public UserManager(int size) {
        this.size = size;
        this.index = 0;
    }

    public void initStorage(){
        listUser = new User[this.size];
    }

    public void addUser(User user) {
        if (index >= size) {
            System.out.println("Full");
            return;
        }
        user.setId(index + 1);
        listUser[index] = user;
        index++;
    }

    public void showList() {
        for (User item: listUser) {
            if (item != null) {
                System.out.println(item.getInfo());
            }
        }
    }
}
