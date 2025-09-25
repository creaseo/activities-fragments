package edu.charlotte.fragments2;

import java.io.Serializable;

public class Profile implements Serializable {
    String Name;
    double Age;

    public Profile(String name, double age) {
        this.Name = name;
        this.Age = age;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public Double getAge() {
        return Age;
    }

    public void setAge(Double age) {
        Age = age;
    }

    @Override
    public String toString() {
        return "Profile{" +
                "Name='" + Name + '\'' +
                ", Age=" + Age +
                '}';
    }
}
