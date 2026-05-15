package com.training.com;

import java.util.ArrayList;
import java.util.Date;

public class Project {

	private String projectName;
	private String projectManager;
	private ArrayList<String> teamMembers;
	private Date startDate;
	
	
	public Project(String projectName, String projectManager, ArrayList<String> teamMembers, Date startDate) {
		super();
		this.projectName = projectName;
		this.projectManager = projectManager;
		this.teamMembers = teamMembers;
		this.startDate = startDate;
	}


	@Override
	public String toString() {
		return "Project [projectName=" + projectName + ", projectManager=" + projectManager + ", teamMembers="
				+ teamMembers + ", startDate=" + startDate + "]";
	}
	
	
	
}
