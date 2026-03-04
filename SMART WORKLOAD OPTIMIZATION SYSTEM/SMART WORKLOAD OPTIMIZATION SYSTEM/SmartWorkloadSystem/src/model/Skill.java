package model;

public class Skill {

    private int skillId;
    private String skillName;
    private int empId;

    public Skill() {}

    public Skill(String skillName, int empId) {
        this.skillName = skillName;
        this.empId = empId;
    }

    public int getSkillId() {
        return skillId;
    }

    public void setSkillId(int skillId) {
        this.skillId = skillId;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }
}