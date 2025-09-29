package Quiz1;
import java.util.Scanner;
import java.util.ArrayList;

abstract class Object3D{
    // ArrayList<String> Nama = new ArrayList<String>();
    // ArrayList<Integer> Volume = new ArrayList<Integer>();
    // ArrayList<Integer> Area = new ArrayList<Integer>();

    String name;
    int radius;
    int height;
    int width;
    int length;
    int side;

    abstract int getVolume();
    abstract int getSurfaceArea();

    void printData() {
        System.out.print("(" + this.getClass().getSimpleName() + ")");
    }
}

class Sphere extends Object3D {
    Sphere(int radius) {
        this.radius = radius;
    }

    @Override
    int getVolume() {
        return 4/3 * 22/7 * radius^3;
    }

    @Override
    int getSurfaceArea() {
        return 4 * 22/7 * radius^2;
    }

    String getSurfaceArea(int a){
        return a + " adalah radiusnya";
    }

    @Override
    void printData() {
        super.printData();
        System.out.println("Volume : " + getVolume() + " ,Surface Area : " + getSurfaceArea());
        System.out.println(getSurfaceArea(radius));
        System.out.println();
    }
}

class Cylinder extends Object3D {
    Cylinder(int radius, int height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    int getVolume() {
        return 22/7 * radius^2 * height;
    }

    @Override
    int getSurfaceArea() {
        return 2 * 22/7 * radius^2 + 2 * 22/7 * radius * height;
    }

    String getSurfaceArea(int a, int b){
        return a + " adalah radiusnya dan " + b + " adalah height nya";
    }

    @Override
    void printData() {
        super.printData();
        System.out.println("Name : " + name + " ,Volume : " + getVolume() + " ,Surface Area : " + getSurfaceArea());
        System.out.println(getSurfaceArea(radius,height));
        System.out.println();
    }
}

class Cuboid extends Object3D {
    Cuboid(int width, int height, int length) {
        this.width = width;
        this.height = height;
        this.length = length;
    }

    @Override
    int getVolume() {
        return length * width * height;
    }

    @Override
    int getSurfaceArea() {
        return 2 * (length * width * height);
    }

    String getSurfaceArea(int a, int b, int c){
        return a + " adalah length, " + b + " adalah width nya dan " + c + " heightnya ";
    }


    @Override
    void printData() {
        super.printData();
        System.out.println("Name : " + name + " ,Volume : " + getVolume() + " ,Surface Area : " + getSurfaceArea());
        System.out.println(getSurfaceArea(length,width,height));
        System.out.println();
    }
}

class Cube extends Object3D {
    Cube(int side) {
        this.side = side;
    }

    @Override
    int getVolume() {
        return side^3;
    }

    @Override
    int getSurfaceArea() {
        return 6 * side^2;
    }
    
    String getSurfaceArea(int a){
        return a + " adalah sidenya";
    }

    @Override
    void printData() {
        super.printData();
        System.out.println("Name : " + name + " ,Volume : " + getVolume() + " ,Surface Area : " + getSurfaceArea());
        System.out.println(getSurfaceArea(side));
        System.out.println();
    }
}

public class Save3D {
    static Scanner sc = new Scanner(System.in);
    static void menu(){
        System.out.println("Menu :");
        System.out.println("1. Add new 3D Object");
        System.out.println("2. Print all");
        System.out.println("0. Exit");
        int pilihan = sc.nextInt();

        switch (pilihan) {
            case 1:
                Object();
            break;

            case 2:
                printAll();
            break;

            case 0:
            break;
        
            default:
            break;
        }
    }

    static void Object(){
        System.out.println("Menu :");
        System.out.println("1. Sphere");
        System.out.println("2. Cylinder");
        System.out.println("3. Cuboid");
        System.out.println("4. Cube");
        System.out.println("0. Back");
        int pilihan = sc.nextInt();

        switch (pilihan) {
            case 1:
                Sphere();
            break;

            case 2:
                Cylinder();
            break;

            case 3:
                Cuboid();
            break;

            case 4:
                Cube();
            break;

            case 0:
                menu();
            break;
        
            default:
            break;
        }
    }

    static void Sphere(){
        System.out.println("Please Insesrt the radius of a Sphere");
        int r = sc.nextInt();

        Object3D A = new Sphere(r);
        A.printData();
        menu();
    }

    static void Cylinder(){
        System.out.println("Please Insesrt the radius and height of a Cylinder");
        int r = sc.nextInt();
        int H = sc.nextInt();

        Object3D B = new Cylinder(r,H);
        B.printData();
        menu();
    }

    static void Cuboid(){
        System.out.println("Please Insesrt the L , W , H of a cuboid");
        int L = sc.nextInt();
        int W = sc.nextInt();
        int H = sc.nextInt();

        Object3D C = new Cuboid(L,W,H);
        C.printData();
        menu();
    }

    static void Cube(){
        System.out.println("Please Insert the side of a cube");
        int s = sc.nextInt();

        Object3D D = new Cube(s);
        D.printData();
        menu();
    }

    static void printAll(){
        // for (String i : Object3D.ArrayList.Nama){
        //     System.out.println(i);
        // }

        System.out.println("Kurang ArrayList asli, aku gak ngerti gimana cara bikin ArrayList.");
        menu();
    }
    

    public static void main(String[] args) {
        menu();
    }
}
