public class Student {

    private String name;
    private int age;
    private int [] grades;
    private int count;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        grades = new int[10];
        count = 0;
    }

    public void addGrade(int grade){
        if (count < grades.length ){
            grades[count] = grade;
            count++;
        }else {
            System.out.println("Больше нельзя добавить оценки");
        }
    }

    public double getAverageGrade(){
        if (count == 0){
            return 0;
        }
        int sum = 0;
        for (int i=0; i<count; i++){
            sum += grades[i];
        }
        return (double) sum/count;
    }

   public void printInformationAboutStudent(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grades: " );

        for (int i=0; i<count; i++){
            System.out.println(grades[i] + " ");
        }

       System.out.println("--------");
       System.out.println("Средний балл: " + getAverageGrade());
    }
}
