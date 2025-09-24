package com.example.practice;

public class Builds {

    enum Element {
        Glacio,
        Fusion,
        Spectro,
        Aero,
        Havoc
    }
    private String charName;
    private Element element;
    private String weaponType;
    private int charImg;

    public Builds (String charName, Element element, String weaponType, int charImg) {

        this.charName = charName;
        this.element = element;
        this.weaponType = weaponType;
        this.charImg = charImg;

    }

    public String getCharName() {
        return charName;
    }

    public void setCharName(String charName) {
        this.charName = charName;
    }

    public Element getElement() {
        return element;
    }

    public void setElement(Element element) {
        this.element = element;
    }

    public String getWeaponType() {
        return weaponType;
    }

    public void setWeaponType(String weaponType) {
        this.weaponType = weaponType;
    }

    public int getCharImg() {
        return charImg;
    }

    public void setCharImg(int charImg) {
        this.charImg = charImg;
    }
}
