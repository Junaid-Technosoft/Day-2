package models;

public class Student {
    private String rollNum;
    private String studentName;
    private String email;
    private Engine e = new Engine();

    //here because Engine class exist in same package as student class, and the type attribute is set to default, that why it is accessible in same package
    //And inside a class only 4 things are allowed
    //1) fields variables (Class variables)
    //2) methods
    //3) constructors
    //4) block ({})
    // so here we used a block to write these statements because directly we cant use statements
    {
        System.out.println(e.type);
        e.helloEngine();
    }


    public String getRollNum() {
        return rollNum;
    }

    public void setRollNum(String rollNum) {
        this.rollNum = rollNum;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
}
