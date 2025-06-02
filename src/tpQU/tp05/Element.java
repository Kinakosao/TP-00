package tpQU.tp05;

import java.util.ArrayList;

public class Element {
    protected String name;
    private ArrayList<Element> components;

    public Element(String name) {
        this.name = name;
        this.components = new ArrayList<Element>();
    }

    public void addElement(Element element) {
        components.add(element);
    }
    public void removeElement(Element element) {
        components.remove(element);
    }
    public ArrayList<Element> getComponents() {
        return components;
    }
    public String getName() {
        return name;
    }

    public String toString() {
        return name;
    }
}
