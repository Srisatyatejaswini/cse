import java.util.*;

class ComparatorAs
{
    int rollno;
    String name,branch;
    double cgpa;

    Student(int rollno,String name,String branch,double cgpa)
    {
        this.rollno=rollno;
        this.name=name;
        this.branch=branch;
        this.cgpa=cgpa;
    }

    void display()
    {
        System.out.println(rollno+" "+name+" "+branch+" "+cgpa);
    }
}

class SortByRollNo implements Comparator<Student>
{
    public int compare(Student s1,Student s2)
    {
        return s1.rollno-s2.rollno;
    }
}

class SortByName implements Comparator<Student>
{
    public int compare(Student s1,Student s2)
    {
        return s1.name.compareTo(s2.name);
    }
}

class SortByBranch implements Comparator<Student>
{
    public int compare(Student s1,Student s2)
    {
        return s1.branch.compareTo(s2.branch);
    }
}

class SortByCgpa implements Comparator<Student>
{
    public int compare(Student s1,Student s2)
    {
        return Double.compare(s1.cgpa,s2.cgpa);
    }
}

public class Program11
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter number of students : ");
        int n=sc.nextInt();

        Student a[]=new Student[n];

        for(int i=0;i<n;i++)
        {
            a[i]=new Student(sc.nextInt(),sc.next(),sc.next(),sc.nextDouble());
        }

        Arrays.sort(a,new SortByRollNo());

        System.out.println("Roll No");
        for(Student s:a)
            s.display();

        Arrays.sort(a,new SortByName());

        System.out.println("Name");
        for(Student s:a)
            s.display();

        Arrays.sort(a,new SortByBranch());

        System.out.println("Branch");
        for(Student s:a)
            s.display();

        Arrays.sort(a,new SortByCgpa());

        System.out.println("CGPA");
        for(Student s:a)
            s.display();
    }
}