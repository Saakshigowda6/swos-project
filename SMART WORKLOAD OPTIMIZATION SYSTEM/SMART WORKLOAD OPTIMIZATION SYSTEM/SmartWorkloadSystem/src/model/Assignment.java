package model;

import java.sql.Date;

public class Assignment {

    private int assignmentId;
    private int empId;
    private int taskId;
    private Date assignedDate;

    public Assignment() {}

    public Assignment(int empId, int taskId, Date assignedDate) {
        this.empId = empId;
        this.taskId = taskId;
        this.assignedDate = assignedDate;
    }

    public int getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(int assignmentId) {
        this.assignmentId = assignmentId;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public Date getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(Date assignedDate) {
        this.assignedDate = assignedDate;
    }
}