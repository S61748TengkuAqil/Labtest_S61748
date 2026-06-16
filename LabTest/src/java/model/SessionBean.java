package model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author MP2-4
 */
public class SessionBean {

    private int sessionId;
    private String name;
    private String branch;
    private String lesson;
    private String status;

    public SessionBean() {
    }

    public SessionBean(int sessionId, String name, String branch, String lesson, String status) {
        this.sessionId = sessionId;
        this.name = name;
        this.branch = branch;
        this.lesson = lesson;
        this.status = status;
    }

    public SessionBean(String name, String branch, String lesson, String status) {
        this.name = name;
        this.branch = branch;
        this.lesson = lesson;
        this.status = status;
    }

    public int getSessionId() {
        return sessionId;
    }

    public void setSessionId(int sessionId) {
        this.sessionId = sessionId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getLesson() {
        return lesson;
    }

    public void setLesson(String lesson) {
        this.lesson = lesson;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
