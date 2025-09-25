package pengurangan2;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
public class Pengurangan2 {
    public static void main(String[] args) {
        int w, x, y, z;
        x = 5;
        w = 5;

        y = 8 - x--;
        z = 8 - --w;

        System.out.println("x = " + x);
        System.out.println("w = " + w);
        System.out.println("y = " + y);
        System.out.println("z = " + z);
    }
}

