package tp07;

import java.util.HashMap;
import java.util.Map;



public class BidirectionalPhoneBook {
    private Map<String,ProPhoneNumber> name2num;
    private Map<String,String> num2name;

    public BidirectionalPhoneBook(){
        name2num= new HashMap<String, ProPhoneNumber>();
        num2name= new HashMap<String, String>();
    }

    public int getNbEntries(){
        return this.name2num.size();
    }
    public boolean alreadyRegistered(String s){
        return this.name2num.containsKey(s) || this.num2name.containsKey(s);
    }

    public boolean add(String name, UniversityDepartment dept, String fourDigits) {
        ProPhoneNumber number= new ProPhoneNumber(fourDigits, dept);
        String numberofname = dept.getDiallingCode() + fourDigits;
        if (alreadyRegistered(name) || alreadyRegistered(numberofname)) return false;
        name2num.put(name, number);
        num2name.put(numberofname, name);
        return true;
    }

    public ProPhoneNumber getProPhoneNumberFromName(String name){
        return this.name2num.get(name);
    }

    public String getNameFromFiveDigits(String fiveDigits){
        return this.num2name.get(fiveDigits);
    }

    public String listing(UniversityDepartment dept) {
        StringBuilder sb = new StringBuilder();
        sb.append(dept.getLabelLong()).append("\n");
    
        for (Map.Entry<String, ProPhoneNumber> entry : name2num.entrySet()) {
            if (entry.getValue().getDepartment() == dept) {
                sb.append(entry.getKey())
                  .append(":")
                  .append(entry.getValue().internToString())
                  .append("\n");
            }
        }
    
        return sb.toString();
    }
    public String listing() {
        StringBuilder sb = new StringBuilder();
    
        for (UniversityDepartment dept : UniversityDepartment.values()) {
            String deptListing = listing(dept);
            if (deptListing.split("\n").length > 1) {
                sb.append(deptListing).append("\n");
            }
        }
    
        return sb.toString();
    }
    
    
}
