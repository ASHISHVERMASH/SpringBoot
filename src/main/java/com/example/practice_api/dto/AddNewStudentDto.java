package com.example.practice_api.dto;

public class AddNewStudentDto {

    private long id;
    private String name;
    private String email;
    private String field;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public StudentDto(long id, String name, String email, String field) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.field = field;
    }

    public StudentDto() {
    }
}
