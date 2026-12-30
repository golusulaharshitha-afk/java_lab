package WEEK4;

class Employee{
    int eid;
    String ename;

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public Employee(int eid, String ename) {
        this.eid = eid;
        this.ename = ename;
    }

    public Employee(String ename) {
        this.ename = ename;
    }

    public Employee(int eid) {
        this.eid = eid;
    }
}

public class EncapsulationExample1 {
    public static void main(String[] args) {
        Employee obj=new Employee(219,"athihsrah");
        obj.setEname("harshitha");

        System.out.println(obj.getEname());
    }
}