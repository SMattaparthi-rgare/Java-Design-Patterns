package com.designpatterns.interpreter23;

import java.util.ArrayList;
import java.util.List;

interface Employee1 
{	
	public boolean interpret(Context1 context);
}
class IndividualEmployee1 implements Employee1
{
	private int yearOfExperience;

	private String currentGrade;	

	public IndividualEmployee1(int experience, String grade){
		this.yearOfExperience=experience;
		this.currentGrade=grade;
	}
	@Override
	public boolean interpret(Context1 context) 
	{

		if(this.yearOfExperience>=context.getYearofExperience() && context.getPermissibleGrades().contains(this.currentGrade))
		{
			return true;
		}
		return false;
	}
}
class OrExpression1 implements Employee1 
{

	private Employee1  emp1;
	private Employee1  emp2;

	public OrExpression1(Employee1 emp1, Employee1 emp2) 
	{ 
		this.emp1 = emp1;
		this.emp2 = emp2;
	}

	@Override
	public boolean interpret(Context1 context)
	{		
		return emp1.interpret(context) || emp2.interpret(context);
	}
}
class AndExpression1 implements Employee1 
{

	private Employee1  emp1;
	private Employee1  emp2;

	public AndExpression1(Employee1 emp1, Employee1 emp2) 
	{ 
		this.emp1 = emp1;
		this.emp2 = emp2;
	}

	@Override
	public boolean interpret(Context1 context)
	{		
		return emp1.interpret(context) && emp2.interpret(context);
	}
}
class NotExpression1 implements Employee1 
{	 
	private Employee1  emp;	   

	public NotExpression1(Employee1  expr) 
	{ 
		this.emp = expr;	      
	}

	@Override
	public boolean interpret(Context1 context)
	{		
		return !emp.interpret(context);
	}
}
class Context1
{	
	private int yearofExperience;	
	private List<String> permissibleGrades;
	public Context1(int experience,String... allowedGrades)
	{
		this.yearofExperience=experience;
		this.permissibleGrades=new ArrayList<>();
		for( String grade:allowedGrades)
		{
			permissibleGrades.add(grade);
		}
	}
	public int getYearofExperience() 
	{
		return yearofExperience;
	}
	public List<String> getPermissibleGrades() 
	{
		return permissibleGrades;
	}
}
class EmployeeBuilder1
{

	// Building the tree
	//Complex Rule-1: emp1 and (emp2 or (emp3 or emp4))

	public Employee1 buildTree(Employee1 emp1, Employee1 emp2,Employee1 emp3,Employee1 emp4) 
	{
		//emp3 or emp4
		Employee1 firstPhase=new OrExpression1(emp3,emp4);
		//emp2 or (emp3 or emp4)
		Employee1 secondPhase=new OrExpression1(emp2,firstPhase);
		//emp1 and (emp2 or (emp3 or emp4))
		Employee1 finalPhase=new AndExpression1(emp1,secondPhase);
		return finalPhase;

	}
	//Complex Rule-2: emp1 or (emp2 and (not emp3 ))
	public Employee1 buildTreeBasedOnRule2(Employee1 emp1, Employee1 emp2,Employee1 emp3) 
	{
		//Not emp3
		Employee1 firstPhase=new NotExpression1(emp3);
		//emp2 or (not emp3)
		Employee1 secondPhase=new AndExpression1(emp2,firstPhase);
		//emp1 and (emp2 or (not emp3 ))
		Employee1 finalPhase=new OrExpression1(emp1,secondPhase);
		return finalPhase;

	}

}
public class ModifiedInterpreterPattern2 {

	public static void main(String[] args) {
		System.out.println("***Modified Interpreter Pattern Demo***\n");

		//Minimum Criteria for promoton is:
		//The year of experience is minimum 10 yrs. and 
		//Employee grade should be either G2 or G3
		Context1 context=new Context1(10,"G2","G3");
		//Different employees with grades
		Employee1 emp1 = new IndividualEmployee1(5,"G1");
		Employee1 emp2 = new IndividualEmployee1(10,"G2");
		Employee1 emp3 = new IndividualEmployee1(15,"G3");
		Employee1 emp4 = new IndividualEmployee1(20,"G4");

		EmployeeBuilder1 builder=new EmployeeBuilder1();		

		//Validating the 1st complex rule
		System.out.println("Is emp1 and any of emp2,emp3, emp4 is eligible for promotion?" +builder.buildTree(emp1,emp2, emp3,emp4).interpret(context));
		System.out.println("Is emp2 and any of emp1,emp3, emp4 is eligible for promotion?" +builder.buildTree(emp2,emp1, emp3,emp4).interpret(context));
		System.out.println("Is emp3 and any of emp1,emp2, emp4 is eligible for promotion?" +builder.buildTree(emp3,emp1, emp2,emp4).interpret(context));
		System.out.println("Is emp4 and any of emp1,emp2, emp3 is eligible for promotion?" +builder.buildTree(emp4,emp1, emp2,emp3).interpret(context));

		System.out.println("");
		//Validating the 2nd complex rule
		System.out.println("Is emp1 or (emp2 but not emp3) is eligible for promotion?" +builder.buildTreeBasedOnRule2(emp1, emp2, emp3).interpret(context));
		System.out.println("Is emp2 or (emp3 but not emp4) is eligible for promotion?" +builder.buildTreeBasedOnRule2(emp2, emp3, emp4).interpret(context));
	}
}


