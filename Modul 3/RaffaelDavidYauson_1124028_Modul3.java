//Self Note
//Modul 3 (3 Konsep utama OOP Abstrraction, Inheritance, Enummeration) saya telah Belajar mengenai bagaiaman caranya untuk menggunakan
// {Enum, abstract, Override, Overloading, Extends class (Inheritance), super}

// -----> Dengan Enum kita menggunakannya untuk mendefinisikan sesuatu dengan terbatas yang dimana di modul 3 ini kita menggunakannya dengan 0 dan 1.
// -----> abstract yang digunakan sebagai parent class yang dimana hanya sebuah kumpulan aksi animal yang umum, Contoh animal bukan lah hewan itu sendiri tetapi mendefinisikan kalau
//        semua hewan itu bisa berbica, berjalan, dst. Jadi dia itu mirip dari sebuah folder seperti folder (foto(yang dimana berisi Foto asli / file foto)).
// -----> Override itu menimpa sebuah functiond dari classParent.
// -----> Overloading menambahkan lebih banyak detail dari sebuah function.
// -----> Extends class (Inheritance), yang dimana itu adalah anakan dari classParent itu. Dia mengambil function dan data variable dari parent.
// -----> Super itu panggilan sebuah function dari classParent. Contoh jika kita ingin menambahkan detail di semua class inheritance maka kita cukup menambahkan info tersebut di parent
//        lalu panggil saja super.funtion(); di semua class inheritance, jadi dia lebih cepat dan tidak redundan.

// itu yang saya pelajari di Modul 3. ヾ(≧▽≦*)o

enum Status {
    DEAD(0), ALIVE(1);
    private final int value;

    Status(int value){
        this.value = value;
    }

    public int getValue(){
        return value;
    }
}

enum Gender {
    MALE(0), FEMALE(1);
    private final int value;

    Gender(int value){
        this.value = value;
    }

    public int getValue(){
        return value;
    }
}

abstract class Animal {
    String name;
    int umur;
    String food;
    Gender gender;
    Status alive;

    abstract String printSound();
    abstract String Move();

    boolean isAlive() {
        if (alive.getValue() == 0) {
            return alive == Status.DEAD;
        }else{
            return alive == Status.ALIVE;
        }
    }

    void printData() {
        System.out.println(name + " ( " + this.getClass().getSimpleName() + " ) ");
    }
}

class cat extends Animal {
    cat(String name, int umur, String food, Gender gender, Status alive) {
        this.name = name;
        this.umur = umur;   
        this.food = food;
        this.gender = gender;
        this.alive = alive;
    }

    @Override
    String printSound() {
        return "MAW";
    }

    @Override
    String Move() {
        return name + ", a healthy little kitty is great at walking :D";
    }

    String Move(int distance){
        return name + " Have Walked " + distance + " Km";
    }

    @Override
    void printData() {
        super.printData();
        System.out.println("Nama : " + name);
        System.out.println("Sound : " + printSound());
        System.out.println("Move : " + Move());
        System.out.println(Move(5));
        System.out.println("Favorite Food : " + food);
        System.out.println("Cat Gender : " + gender.getValue());
        System.out.println("Status Hidup: " + isAlive());
        System.out.println();
    }
}

class doge extends Animal {
    doge(String name, int umur, String food, Gender gender, Status alive) {
        this.name = name;
        this.umur = umur;
        this.food = food;
        this.gender = gender;
        this.alive = alive;
    }

    @Override
    String printSound() {
        return "Woof";
    }

    @Override
    String Move() {
        return name + ", a healthy little puppy is great at walking :D";
    }

    String Move(int time){
        return name + " is excited to walk with his friend at " + time + " PM";
    }

    @Override
    void printData() {
        super.printData();
        System.out.println("Nama : " + name);
        System.out.println("Umur Anjing : " + umur);
        System.out.println("Sound : " + printSound());
        System.out.println("Move : " + Move());
        System.out.println(Move(5));
        System.out.println("Favorite Food : " + food);
        System.out.println("doge Gender : " + gender.getValue());
        System.out.println("Status Hidup: " + isAlive());
        System.out.println();
    }
}

class duck extends Animal {
    duck(String name, int umur, String food, Gender gender, Status alive) {
        this.name = name;
        this.umur = umur;
        this.food = food;
        this.gender = gender;
        this.alive = alive;
    }

    @Override
    String printSound() {
        return "kuebek";
    }

    @Override
    String Move() {
        return name + ", a healthy little duck is great at swimming :D";
    }

    String Move(int money){
        return name + " is rich, he has a lot of money. Probably like " + money + "$";
    }

    @Override
    void printData() {
        super.printData();
        System.out.println("Nama : " + name);
        System.out.println("Umur duck : " + umur);
        System.out.println("Sound : " + printSound());
        System.out.println("Move : " + Move());
        System.out.println(Move(1000000000));
        System.out.println("Favorite Food : " + food);
        System.out.println("duck Gender : " + gender.getValue());
        System.out.println("Status Hidup: " + isAlive());
        System.out.println();
    }
}

class horse extends Animal {
    horse(String name, int umur, String food, Gender gender, Status alive){
        this.name = name;
        this.umur = umur;
        this.food = food;
        this.gender = gender;
        this.alive = alive;
    }

    @Override
    String printSound(){
        return "frushss";
    }

    @Override
    String Move() {
        return name + ", This horse is good at running. Must have been trained for the olimpics :D";
    }

    String Move(int speed){
        return name + " HE CAN RUN " + speed + " KM AN HOUR ?!";
    }

    @Override
    void printData(){
        super.printData();
        System.out.println("Nama : " + name);
        System.out.println("Umur Kuda : " + umur);
        System.out.println("Sound : " + printSound());
        System.out.println("Move : " + Move());
        System.out.println(Move(60));
        System.out.println("Favorite Food : " + food);
        System.out.println("Horse Gender : " + gender.getValue());
        System.out.println("Status Hidup : " + isAlive());
    }
}

public class RaffaelDavidYauson_1124028_Modul3 {
    public static void main(String[] args) {
        Animal A = new cat("Misil Tempur", 2, "Ikan bakar", Gender.FEMALE, Status.ALIVE);
        Animal B = new doge("Scooby doo" , 7 , "Scooby Snacks" , Gender.MALE , Status.ALIVE);
        Animal C = new duck("donald Duck" , 91 , "Bologna Sandwich" , Gender.MALE , Status.ALIVE);
        Animal D = new horse("Gold Ship" , 16 , "Hay" , Gender.MALE , Status.ALIVE);

        A.printData();
        B.printData();
        C.printData();
        D.printData();
        
    }
}
