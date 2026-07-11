package com.assignment;

public class Soldier {
    private Weapon weapon;

    public Soldier(Weapon weapon) {
        this.weapon = weapon;
    }

    public void perform() {
        weapon.attack();
    }
}
