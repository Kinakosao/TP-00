package tpQU.tp05;

import java.util.ArrayList;

public class Machine extends Element{

    Machine(String username){
        super(username);
    }

    public void addElementToMachine(Element element) {
        rootElement.addElement(element);
    }

    public void removeElementFromMachine(Element element) {
        rootElement.removeElement(element);
    }

    public void displayMachine() {
        System.out.println(rootElement.getName() + ":");
        displayElements(rootElement, 1);
    }
}
