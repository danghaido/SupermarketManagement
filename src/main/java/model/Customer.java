package model;

import java.util.Date;

public class Customer extends User {
    private int memberLevel;
    private int points;

    public Customer() {}

    public Customer(String username, String password, String name, Date dob, String address, int memberLevel, int points) {
        super(username, password, name, dob, address);
        this.memberLevel = memberLevel;
        this.points = points;
    }

    public int getMemberLevel() {
        return memberLevel;
    }

    public void setMemberLevel(int memberLevel) {
        this.memberLevel = memberLevel;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}
