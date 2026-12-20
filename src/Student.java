public class Student extends Person{

    int gpa;

    Student(String first, String last, int gpa){
        super(first, last);
        this.first = first;
        this.last = last;
        this.gpa = gpa;
    }
    void is(){
        System.out.println(this.first + " " + this.last + "your gpa is " + this.gpa);
    }
}
//