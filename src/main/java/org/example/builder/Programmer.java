package org.example.builder;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
public class Programmer {
    private final String firstName;
    private final String lastName;
    private final int age;
    private final String hurdSkill;
    private final String softSkills;

    private Programmer(String firstName, String lastName, int age, String hurdSkill, String softSkills) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.hurdSkill = hurdSkill;
        this.softSkills = softSkills;
    }

    public static class Builder{
        private String firstName;
        private String lastName;
        private int age;
        private String hurdSkill;
        private String softSkills;

        public Builder firstName(String firstName){
            this.firstName = firstName;
            return this;
        }
        public Builder lastName(String lastName){
            this.lastName = lastName;
            return this;
        }
        public Builder age(int age){
            this.age = age;
            return this;
        }
        public Builder hurdSkill(String hurdSkill){
            this.hurdSkill = hurdSkill;
            return this;
        }
        public Builder softSkills(String softSkills){
            this.softSkills = softSkills;
            return this;
        }
        public Programmer build(){
            return new Programmer(firstName, lastName, age, hurdSkill, softSkills);
        }

    }
        public static void main(String[] args) {
            Programmer p1 = new Programmer.Builder()
                    .firstName("Ivan")
                    .lastName("Obramovich")
                    .build();

}
}