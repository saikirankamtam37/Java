public class employee {
    int empid;
    String empname;
    String empdesg;
    double empsal;
    int performancerating;

    employee(int id,String name,int rating) {
        this.empid=id;
        this.empname=name;
        this.performancerating=rating;
    }
 // getters
    public int getEmpid() {
        return empid;
    }

    public String getEmpname() {
        return empname;
    }

    public String getEmpdesg() {
        return empdesg;
    }

    public double getEmpsal() {
        return empsal;
    }

    public int getPerformancerating() {
        return performancerating;
    }

    // setters

    public void setEmpdesg(String empdesg) {
        this.empdesg = empdesg;
    }

    public void setEmpsal(double empsal) {
        this.empsal = empsal;
    }
    public void display(){
        System.out.println("before promotion: ");
        System.out.println("employee id:"+empid);
        System.out.println("emp name:"+empname);
        System.out.println("emp degn:"+empdesg);
        System.out.println("emp sal:"+empsal);
        System.out.println("rating :"+performancerating);
    }

    // BLC
    public void promoteemployee(){
        if(performancerating>=4) {
            System.out.println();
            System.out.println("After Promotion");
            System.out.println("New designatin :senior developer");
            empsal=empsal*1.2;
            System.out.println("updated sal:"+ empsal);


        }
        else{
            System.out.println("no promition");
        }
    }

}
