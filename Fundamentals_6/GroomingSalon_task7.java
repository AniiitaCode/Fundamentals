package Fundamentals.Fundamentals_6;


import java.util.ArrayList;
import java.util.List;

public class GroomingSalon_task7 {

    public static class Main {
        public static void main(String[] args) {
            GroomingSalon salon = new GroomingSalon(20);


            Pet dog = new Pet("Ellias", 5, "Tim");


            System.out.println(dog);


            salon.add(dog);


            System.out.println(salon.remove("Ellias"));
            System.out.println(salon.remove("Pufa"));

            Pet cat = new Pet("Bella", 2, "Mia");
            Pet bunny = new Pet("Zak", 4, "Jon");

            salon.add(cat);
            salon.add(bunny);


            Pet pet = salon.getPet("Bella", "Mia");
            System.out.println(pet);


            System.out.println(salon.getCount());


            System.out.println(salon.getStatistics());


        }
    }

    public static class Pet {

        private String name;
        private int age;
        private String owner;


        public Pet(String name, int age, String owner) {

            this.name = name;
            this.age = age;
            this.owner = owner;
        }


        public String getName() {
            return this.name;
        }

        public void setName(String name) {
            this.name = name;
        }


        public int getAge() {
            return this.age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public String getOwner() {
            return this.owner;
        }

        public void setOwner(String owner) {
            this.owner = owner;
        }


        @Override
        public String toString() {
            return this.name + " " + this.age + " - (" + this.owner + ")";
        }
    }

    public static class GroomingSalon {

        private final List<Pet> data;
        private final int capacity;


        public GroomingSalon(int capacity) {
            this.capacity = capacity;
            this.data = new ArrayList<>();
        }


        public void add(Pet pet) {
            if (this.data.size() < this.capacity) {
                this.data.add(pet);
            }
        }


        public boolean remove(String name) {

            for (Pet pet : this.data) {
                if (pet.getName().equals(name)) {
                    this.data.remove(pet);
                    return true;
                }
            }

            return false;
        }


        public Pet getPet(String name, String owner) {
            for (Pet pet : this.data) {
                if (pet.getName().equals(name) && pet.getOwner().equals(owner)) {
                    return pet;
                }
            }

            return null;
        }


        public int getCount() {
            return this.data.size();
        }


        public String getStatistics() {
            StringBuilder output = new StringBuilder();

            output.append("The grooming salon has the following clients:\n");

            for (Pet pet : this.data) {
                output.append(pet.getName()).append(" ").append(pet.getOwner()).append("\n");
            }

            return output.toString();
        }
    }


}
