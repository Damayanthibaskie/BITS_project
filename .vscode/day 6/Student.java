public class Student {
    private String name;           
    String subject;     
    protected double amount; 
    String department;  
      
    public Student(String name, String subject, double amount, String department){
        this.name = name;
        this.subject = subject;
        this.amount = amount;
        this.department = department;

    }

    public void displayDetails(){
        System.out.println("Acces inside Student class: ");
        System.out.println("Name : "+name);
        System.out.println("subject: "+subject);
        System.out.println("Amount : "+amount);
        System.out.println("Department : "+department);
    }
    public static void main(String[] args) {
        Student std1 = new Student(" Damayanthi", "Java Programming", 50000.0, "CSE");
        std1.displayDetails();

        
    }
    }
 
    

