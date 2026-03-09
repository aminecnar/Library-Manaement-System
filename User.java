import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class User {
    private String id;
    private String name;
    private String phoneNumber;
    private String typeLetter;
    private int maxItem=0;
    private int penalty=0;
    private List<LibraryItem> borrowedItems = new ArrayList<>(); // isim değiş
    private List<LibraryItem> penaltyItem = new ArrayList<>();
    public static void writeText(String fileName, String text) {
        //method that prints the operations performed to a text file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(text);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void borrowItem(User user, LibraryItem item, String[] commandRow, String fileName,LocalDate currentDate){
        /*method that lends an item to a user when certain conditions are met .
          These conditions vary depending on the user's type*/
    }
    public void penaltyController(User user,LocalDate currentDate){
        /*method that checks whether the items borrowed by the user have
          passed their delivery date and if so, gives a penalty*/
    }
    public  void timeoutControl(LibraryItem item,LocalDate currentDate,String oldItemDate){
        /*method that finds the difference between the item's borrowed date and current date,
          checks whether the item's delivery date has passed according to the user type,
          and performs the necessary actions if it has passed*/
    }
    protected static long dayDifference(LocalDate currentDate, String oldItemDate){
        /* method that converts the borrowed date of the string type item to LocalDate
           and takes the difference with the current date */
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate oldDate= LocalDate.parse(oldItemDate,formatter);
        return ChronoUnit.DAYS.between(oldDate,currentDate)+1;
    }
    public void returnItem( LibraryItem item, String fileName){
        /*method that makes the status of the item to be returned available
          and reduces the number of books the user has borrowed*/
        item.setStatus("Available");
        item.setBorrowedBy(null);
        item.setBorrowedDate(null);
        getBorrowedItem().remove(item);
        setMaxItem(getBorrowedItem().size());
        writeText(fileName, getName() + " successfully returned " + item.getName());
    }
    public void payPenalty(String fileName){
        // method that pays the penalty  and resets the penalty count
        getPenaltyItem().clear();
        setPenalty(0);
        setMaxItem(getBorrowedItem().size());
        writeText(fileName,getName()+" has paid penalty");
    }
    public int getPenalty() {
        return penalty;
    }
    public void setPenalty(int penalty) {
        this.penalty = penalty;
    }
    public int getMaxItem() {
        return maxItem;
    }
    public void setMaxItem(int maxItem) {
        this.maxItem = maxItem;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getTypeLetter() {
        return typeLetter;
    }
    public void setTypeLetter(String typeLetter) {
        this.typeLetter = typeLetter;
    }
    public List<LibraryItem> getPenaltyItem() {
        return penaltyItem;
    }
    public void setPenaltyItem(List<LibraryItem> penaltyItem) {
        this.penaltyItem = penaltyItem;
    }
    public void  penaltyIncrease(){
        this.penalty=penalty+2;
    }

    public List<LibraryItem> getBorrowedItem() {
        return borrowedItems;
    }
    public void setBorrowedItem(List<LibraryItem> borrowdItem) {
        this.borrowedItems = borrowdItem;
    }
}

 class Student extends User{
    private String department;
    private String faculty;
    private String grade;
    public Student (String letter,String name,String id,String phoneNumber,String department,String faculty,String grade){
        //Method that automatically fills the attributes when creating an object from the Student class
        setTypeLetter(letter);
        setName(name);
        setId(id);
        setPhoneNumber(phoneNumber);
        setDepartment(department);
        setFaculty(faculty);
        setGrade(grade);
    }
    @Override
    public void borrowItem(User user, LibraryItem item, String[] commandRow, String fileName,LocalDate currentDate) {
        //method that lends an item to a user when certain conditions are met
        int penaltyCount = 6;
        int maxBorrowedItemCount = 5;
        if (getPenalty()< penaltyCount){ //Checks if the penalty is less than 6
            if (getMaxItem()< maxBorrowedItemCount) { //Checks whether the number of borrowed items is less than the maximum number of items allowed for a student
                if (!item.getType().equals("reference")) {//Checks that the item is not of reference type
                    if (item.getStatus().equals("Available")) {//Checks if the item is currently available
                        item.setBorrowedDate(commandRow[3]);
                        item.setBorrowedBy(user.getName());
                        item.setStatus("Borrowed");
                        getBorrowedItem().add(item);
                        penaltyController(user,currentDate);
                        writeText(fileName,getName() + " successfully borrowed! " + item.getName());
                    } else {
                        writeText(fileName,getName() + " cannot borrow " + item.getName() + ", it is not available!");
                    }
                } else {
                    writeText(fileName,getName() + " cannot borrow reference item!");
                }
            } else{
                writeText(fileName,getName()+" cannot borrow "+item.getName()+", since the borrow limit has been reached!");
            }
        } else {
            writeText(fileName,getName()+" cannot borrow "+item.getName()+", you must first pay the penalty amount! 6$");
        }
    }
     @Override
     public void penaltyController(User user, LocalDate currentDate){
         /*method that checks whether the items borrowed by the user have
         passed their delivery date and if so, gives a penalty*/
         for (LibraryItem item:getBorrowedItem()){
             timeoutControl(item,currentDate,item.getBorrowedDate());
         }
         for (LibraryItem penaltyItem:getPenaltyItem()){
             getBorrowedItem().remove(penaltyItem);
         }
         setMaxItem(getBorrowedItem().size());
     }
    @Override
    public  void timeoutControl(LibraryItem item,LocalDate currentDate,String oldItemDate){
        /*method that finds the difference between the item's borrowed date and current date,
        checks whether the item's delivery date has passed according to the Student user,
        and performs the necessary actions if it has passed*/
        long difference = dayDifference(currentDate,oldItemDate);
        if (difference>30){
            penaltyIncrease();
            item.setBorrowedDate(null);
            item.setBorrowedBy(null);
            item.setStatus("Available");
            getPenaltyItem().add(item);
        }
    }
    @Override
    public void returnItem( LibraryItem item, String fileName){
        /*method that makes the status of the item to be returned available
          and reduces the number of books the user has borrowed*/
        super.returnItem(item,fileName);
    }
    @Override
    public void payPenalty(String fileName){
        // method that pays the penalty  and resets the penalty count
        super.payPenalty(fileName);
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getFaculty() {
        return faculty;
    }
    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }
    public String getGrade() {
        return grade;
    }
    public void setGrade(String grade) {
        this.grade = grade;
    }
}


class AcademicMember extends User{
    private String department;
    private String faculty;
    private String title;
    public AcademicMember(String letter,String name,String id,String phoneNumber,String department,String faculty,String title){
        //Method that automatically fills the attributes when creating an object from the AcademicMember class
        setTypeLetter(letter);
        setName(name);
        setId(id);
        setPhoneNumber(phoneNumber);
        setDepartment(department);
        setFaculty(faculty);
        setTitle(title);
    }
    @Override
    public void borrowItem(User user, LibraryItem item, String[] commandRow, String fileName,LocalDate currentDate) {
        //method that lends an item to a user when certain conditions are met
        int penaltyCount = 6;
        int maxBorrowedItemCount = 3;
        if (getPenalty()< penaltyCount){//Checks if the penalty is less than 6
            if (getMaxItem()< maxBorrowedItemCount) { //Checks whether the number of borrowed items is less than the maximum number of items allowed for a academic member
                if (item.getStatus().equals("Available")) {//Checks if the item is currently available
                    item.setBorrowedDate(commandRow[3]);
                    item.setBorrowedBy(user.getName());
                    item.setStatus("Borrowed");
                    getBorrowedItem().add(item);
                    penaltyController(user,currentDate);
                    writeText(fileName,getName() + " successfully borrowed! " + item.getName());
                } else {
                    writeText(fileName,getName() + " cannot borrow " + item.getName() + ", it is not available!");
                }
            }else{
                writeText(fileName,getName()+" cannot borrow "+item.getName()+", since the borrow limit has been reached!");
            }
        }else {
            writeText(fileName,getName()+" cannot borrow "+item.getName()+", you must first pay the penalty amount! 6$");
        }
    }
    @Override
    public void penaltyController(User user, LocalDate currentDate){
        /*method that checks whether the items borrowed by the user have
         passed their delivery date and if so, gives a penalty*/
        for (LibraryItem item:getBorrowedItem()){
            timeoutControl(item,currentDate,item.getBorrowedDate());
        }
        for (LibraryItem penaltyItem:getPenaltyItem()){
            getBorrowedItem().remove(penaltyItem);
        }
        setMaxItem(getBorrowedItem().size());
    }
    @Override
    public  void timeoutControl(LibraryItem item,LocalDate currentDate,String oldItemDate){
        /*method that finds the difference between the item's borrowed date and current date,
        checks whether the item's delivery date has passed according to the academic member user,
        and performs the necessary actions if it has passed*/
        long difference=dayDifference(currentDate,oldItemDate);
        if (difference>15){
            penaltyIncrease();
            item.setBorrowedDate(null);
            item.setBorrowedBy(null);
            item.setStatus("Available");
            getPenaltyItem().add(item);
        }
    }
    @Override
    public void returnItem( LibraryItem item, String fileName){
        /*method that makes the status of the item to be returned available
          and reduces the number of books the user has borrowed*/
        super.returnItem(item,fileName);
    }
    @Override
    public void payPenalty(String fileName){
        // method that pays the penalty  and resets the penalty count
        super.payPenalty(fileName);
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getFaculty() {
        return faculty;
    }
    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
}
class Guest extends User {
    private String occupation ;
    public Guest(String letter,String name,String id,String phoneNumber,String occupation) {
        //Method that automatically fills the attributes when creating an object from the Guest class
        setTypeLetter(letter);
        setName(name);
        setId(id);
        setPhoneNumber(phoneNumber);
        setOccupation(occupation);
    }
    @Override
    public void borrowItem(User user, LibraryItem item, String[] commondRow, String fileName,LocalDate currentDate) {
        //method that lends an item to a user when certain conditions are met
        int penaltyCount = 6;
        int maxBorrowedItemCount = 1;
        if (getPenalty()< penaltyCount){//Checks if the penalty is less than 6
            if (getMaxItem()< maxBorrowedItemCount) {//Checks whether the number of borrowed items is less than the maximum number of items allowed for a guest
                if (!item.getType().equals("rare") && !item.getType().equals("limited")) { //Checks that the item is not of rare or limited type
                    if (item.getStatus().equals("Available")) { //Checks if the item is currently available
                        item.setBorrowedDate(commondRow[3]);
                        item.setBorrowedBy(user.getName());
                        item.setStatus("Borrowed");
                        getBorrowedItem().add(item);
                        penaltyController(user,currentDate);
                        writeText(fileName,getName() + " successfully borrowed! " + item.getName());
                    } else {
                        writeText(fileName,getName() + " cannot borrow " + item.getName() + ", it is not available!");
                    }
                } else {
                    writeText(fileName,getName() + " cannot borrow "+item.getType()+" item!");
                }
            }else{
                writeText(fileName,getName()+" cannot borrow "+item.getName()+", since the borrow limit has been reached!");
            }
        }else {
            writeText(fileName,getName()+" cannot borrow "+item.getName()+", you must first pay the penalty amount! 6$");
        }
    }
    @Override
    public void penaltyController(User user, LocalDate currentDate){
        /*method that checks whether the items borrowed by the user have
         passed their delivery date and if so, gives a penalty*/
        for (LibraryItem item:getBorrowedItem()){
            timeoutControl(item,currentDate,item.getBorrowedDate());
        }
        for (LibraryItem penaltyItem:getPenaltyItem()){
            getBorrowedItem().remove(penaltyItem);
        }
        setMaxItem(getBorrowedItem().size());
    }
    @Override
    public  void timeoutControl(LibraryItem item,LocalDate currentDate,String oldItemDate){
        /*method that finds the difference between the item's borrowed date and current date,
        checks whether the item's delivery date has passed according to the guest user,
        and performs the necessary actions if it has passed*/
        long difference=dayDifference(currentDate,oldItemDate);
        if (difference>7){
            penaltyIncrease();
            item.setBorrowedDate(null);
            item.setBorrowedBy(null);
            item.setStatus("Available");
            getPenaltyItem().add(item);
        }
    }
    @Override
    public void returnItem( LibraryItem item, String fileName){
        /*method that makes the status of the item to be returned available
          and reduces the number of books the user has borrowed*/
        super.returnItem(item,fileName);
    }
    @Override
    public void payPenalty(String fileName){
        // method that pays the penalty  and resets the penalty count
        super.payPenalty(fileName);
    }
    public String getOccupation() {
        return occupation;
    }
    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

}


