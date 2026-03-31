/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q3;

import java.util.Hashtable;
import java.util.Scanner;

/**
 *
 * @author root
 */
public class Main {
    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter rows: ");
            int r = sc.nextInt();
            System.out.print("Enter columns: ");
            int c = sc.nextInt();

            DataTable dt = new DataTable(r, c);

            while (true) {
                System.out.println("\n1.Insert Value\n2.Display\n3.Insert Row\n4.Delete Row");
                System.out.println("5.Insert Column\n6.Delete Column\n7.Set Features\n8.Populate Hashtable\n9.Exit");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Row Col Value: ");
                        dt.insertValue(sc.nextInt(), sc.nextInt(), sc.next());
                        break;

                    case 2:
                        dt.displayTable();
                        break;

                    case 3:
                        dt.insertRow();
                        break;

                    case 4:
                        dt.deleteRow();
                        break;

                    case 5:
                        dt.insertColumn();
                        break;

                    case 6:
                        dt.deleteColumn();
                        break;

                    case 7:
                        dt.setForegroundColor("Black");
                        dt.setBackgroundColor("White");
                        dt.setFont("Arial");
                        System.out.println("Features Set");
                        break;

                    case 8:
                        Hashtable<Integer, String> ht = new Hashtable<>();
                        ht.put(1, "A");
                        ht.put(2, "B");
                        ht.put(3, "C");
                        dt.populateFromHashtable(ht);
                        break;

                    case 9:
                        return;
                }
            }

        } catch (TableException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
