package org.example;

public class Student {
    private String name;
    private int semester;
    private boolean isActive;

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active){
        isActive = active;
    }

    public boolean isDoingMBKM(){
        return semester >= 6 && isActive;
    }
}
