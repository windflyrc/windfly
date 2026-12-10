package com.aiCh.po.courseScheduling;

public class Classes {
    int class_ID;
    String name;
    int teacher_ID;
    int school_ID;
    int finished;
    int class_time;

    public Classes(int class_ID, String name, int teacher_ID, int school_ID, int finished, int class_time) {
        this.class_ID = class_ID;
        this.name = name;
        this.teacher_ID = teacher_ID;
        this.school_ID = school_ID;
        this.finished = finished;
        this.class_time = class_time;
    }

    public int getClass_ID() {
        return class_ID;
    }

    public void setClass_ID(int class_ID) {
        this.class_ID = class_ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTeacher_ID() {
        return teacher_ID;
    }

    public void setTeacher_ID(int teacher_ID) {
        this.teacher_ID = teacher_ID;
    }

    public int getSchool_ID() {
        return school_ID;
    }

    public void setSchool_ID(int school_ID) {
        this.school_ID = school_ID;
    }

    public int getFinished() {
        return finished;
    }

    public void setFinished(int finished) {
        this.finished = finished;
    }

    public int getClass_time() {
        return class_time;
    }

    public void setClass_time(int class_time) {
        this.class_time = class_time;
    }

    @Override
    public String toString() {
        return "Classes{" +
                "class_ID=" + class_ID +
                ", name='" + name + '\'' +
                ", teacher_ID=" + teacher_ID +
                ", school_ID=" + school_ID +
                ", finished=" + finished +
                ", class_time=" + class_time +
                '}';
    }
}
