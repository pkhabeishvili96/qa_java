package com.example;

import java.util.ArrayList;
import java.util.List;

public class Alex extends Lion {

    boolean hasMane;

    public Alex(Feline feline) {
        super(feline);
        this.hasMane = true;
    }

    @Override
    public int getKittens() {
        return 0;
    }

    public boolean doesHaveMane() {
        return hasMane;
    }

    public List<String> getFood() throws Exception {
        return feline.getFood("Хищник");
    }

    public List<String> getFriends() {
        List<String> friends = new ArrayList<>();
        friends.add("Марти");
        friends.add("Глория");
        friends.add("Мелман");
        return friends;
    }

    public String getPlaceOfLiving() {
        return "Нью-Йоркский зоопарк";
    }
}
