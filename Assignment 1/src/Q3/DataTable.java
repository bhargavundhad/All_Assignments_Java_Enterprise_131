/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q3;

import java.util.Hashtable;

/**
 *
 * @author root
 */
public class DataTable implements Featurable {

    private String[][] table;
    private int rows;
    private int cols;

    private String foreground;
    private String background;
    private String font;

    public DataTable(int rows, int cols) throws TableException {
        if (rows > 200 || cols > 200) {
            throw new TableException("Rows or Columns can not exceed 200");
        }
        this.rows = rows;
        this.cols = cols;
        table = new String[rows][cols];
    }

    public void insertValue(int r, int c, String value) {
        table[r][c] = value;
    }

    public void displayTable() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print((table[i][j] == null ? "-" : table[i][j]) + "\t");
            }
            System.out.println();
        }
    }

    public void insertRow() throws TableException {
        if (rows + 1 > 200) {
            throw new TableException("Maximum row limit exceeded");
        }

        String[][] newTable = new String[rows + 1][cols];
        for (int i = 0; i < rows; i++) {
            newTable[i] = table[i];
        }

        table = newTable;
        rows++;
    }

    public void deleteRow() {
        if (rows <= 1) {
            return;
        }

        String[][] newTable = new String[rows - 1][cols];
        for (int i = 0; i < rows - 1; i++) {
            newTable[i] = table[i];
        }

        table = newTable;
        rows--;
    }

    public void insertColumn() throws TableException {
        if (cols + 1 > 200) {
            throw new TableException("Maximum column limit exceeded");
        }

        String[][] newTable = new String[rows][cols + 1];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                newTable[i][j] = table[i][j];
            }
        }

        table = newTable;
        cols++;
    }

    public void deleteColumn() {
        if (cols <= 1) {
            return;
        }

        String[][] newTable = new String[rows][cols - 1];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols - 1; j++) {
                newTable[i][j] = table[i][j];
            }
        }

        table = newTable;
        cols--;
    }

    public void populateFromHashtable(Hashtable<Integer, String> data) {
        int index = 0;
        for (int key : data.keySet()) {
            table[index / cols][index % cols] = data.get(key);
            index++;
            if (index >= rows * cols) {
                break;
            }
        }
    }

    public void setForegroundColor(String color) {
        this.foreground = color;
    }

    public void setBackgroundColor(String color) {
        this.background = color;
    }

    public void setFont(String font) {
        this.font = font;
    }

    public String getForeGroundColor() {
        return foreground;
    }

    public String getBackgroundColor() {
        return background;
    }

    public String getFont() {
        return font;
    }
}
