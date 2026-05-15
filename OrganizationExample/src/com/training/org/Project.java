package com.training.org;

import java.util.ArrayList;
import java.util.Date;

public class Project {
	private String projectName;
	private String clientName;
	private ArrayList<String> techStack;
	private ArrayList<Employee> projMembers;
	private Date startDate;

	public Project() {
		super();
		this.projectName = "";
		this.clientName = "";
		this.techStack = new ArrayList<>();

		this.projMembers = new ArrayList<>();
	}

	public Project(String projectName, String clientName, ArrayList<String> techStack, ArrayList<Employee> projMembers,
			Date startDate) {
		super();
		this.projectName = projectName;
		this.clientName = clientName;
		this.techStack = techStack;
		this.projMembers = projMembers;
		this.startDate = startDate;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public ArrayList<String> getTechStack() {
		return techStack;
	}

	public void setTechStack(ArrayList<String> techStack) {
		this.techStack = techStack;
	}

	public ArrayList<Employee> getProjMembers() {
		return projMembers;
	}

	public void setProjMembers(ArrayList<Employee> projMembers) {
		this.projMembers = projMembers;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	@Override
	public String toString() {
		return "Project [projectName=" + projectName + ", clientName=" + clientName + ", techStack=" + techStack
				+ ", projMembers=" + projMembers + ", startDate=" + startDate + "]";
	}

}
