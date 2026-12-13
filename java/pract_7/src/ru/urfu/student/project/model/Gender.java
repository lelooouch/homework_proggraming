package ru.urfu.student.project.model;

public enum Gender {
    MALE("Мужской", "Man"),
    FEMALE("Женский", "Woman");

    private final String displayNameRu;
    private final String displayNameEn;

    Gender(String displayNameRu, String displayNameEn) {
        this.displayNameRu = displayNameRu;
        this.displayNameEn = displayNameEn;
    }

    public String getDisplayName() { return displayNameRu; }
    public String getDisplayNameEn() { return displayNameEn; }

    @Override
    public String toString() {
        return displayNameRu + "(" + displayNameEn + ")";
    }
}
