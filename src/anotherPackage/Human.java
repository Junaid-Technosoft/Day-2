package anotherPackage;


import models.Engine;

public class Human {
    private String name;
    private int age;
    private float height;
    private String skinColor;
    private Engine e = new Engine();

    {
        //Cannot access e.type here because it is of default type and default variables are only accessible in same package or same class
        //System.out.println(e.type);


    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public float getHeight() {
        return height;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public String getSkinColor() {
        return skinColor;
    }

    public void setSkinColor(String skinColor) {
        this.skinColor = skinColor;
    }
}
