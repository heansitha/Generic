package co.istad.generictype;

import java.math.BigDecimal;

public class Teacher extends Person{
    private BigDecimal salary;

    public BigDecimal getSalary(){
        return salary;
    }

    public void setSalary(BigDecimal salary){
        this.salary = salary;
    }

    public Teacher(String name, String gender, Double height , BigDecimal salary) {
        super(name, gender, height);
        this.salary = salary;
    }
}
