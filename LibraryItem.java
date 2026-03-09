public class LibraryItem {
    private String id;
    private String name;
    private String type;
    private String category;
    private String status = "Available";
    private String borrowedDate;
    private String borrowedBy;
    private String typeLetter;
    public String getBorrowedDate() {
        return borrowedDate;
    }
    public void setBorrowedDate(String borrowedDate) {
        this.borrowedDate = borrowedDate;
    }
    public String getBorrowedBy() {
        return borrowedBy;
    }
    public void setBorrowedBy(String borrowedBy) {
        this.borrowedBy = borrowedBy;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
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
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public String getTypeLetter() {
        return typeLetter;
    }
    public void setTypeLetter(String typeLetter) {
        this.typeLetter = typeLetter;
    }
}
class Book extends LibraryItem {
    private String author;
    public Book(String letter,String id,String name,String author,String category,String type){
        //Method that automatically fills the attributes when creating an object from the Book class
        setTypeLetter(letter);
        setId(id);
        setName(name);
        setAuthor(author);
        setCategory(category);
        setType(type);
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
}
 class Magazine extends LibraryItem {
    private String publisher;
    public Magazine(String letter,String id,String name, String publisher,String category,String type){
        //Method that automatically fills the attributes when creating an object from the Magazine class
        setTypeLetter(letter);
        setId(id);
        setName(name);
        setPublisher(publisher);
        setCategory(category);
        setType(type);
    }
    public String getPublisher() {
        return publisher;
    }
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}

  class DVD extends LibraryItem {
    private String director;
    private String runtime;
    public DVD (String letter,String id,String name,String director,String category,String runtime,String type){
        //Method that automatically fills the attributes when creating an object from the DVD class
        setTypeLetter(letter);
        setId(id);
        setName(name);
        setDirector(director);
        setCategory(category);
        setRuntime(runtime);
        setType(type);
    }
    public String getDirector() {
        return director;
    }
    public void setDirector(String director) {
        this.director = director;
    }
    public String getRuntime() {
        return runtime;
    }
    public void setRuntime(String runtime) {
        this.runtime = runtime;
    }
}
