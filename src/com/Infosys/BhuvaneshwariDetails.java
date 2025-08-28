package com.Infosys;

import com.Sample.shanmugamDetails;
import com.Cognizant.EmployeeDetails;

public class BhuvaneshwariDetails {

	private void bhuvaneshwariId() {
		System.out.println("Bhuvaneshwari Id is 1968");
	}

	private void bhuvaneshwariDepartment() {
		System.out.println("Bhuvaneshwari Department is CSC");
	}

	public static void main(String[] args) {

		BhuvaneshwariDetails bh = new BhuvaneshwariDetails();
		bh.bhuvaneshwariId();
		bh.bhuvaneshwariDepartment();

		shanmugamDetails sh = new shanmugamDetails();
		sh.shanmugamId();
		sh.shanmugamdepartment();

		EmployeeDetails em = new EmployeeDetails();
		em.employeeId();
		em.employeeName();
		em.employeeRole();
	}

}
