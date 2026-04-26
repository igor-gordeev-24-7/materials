package HW.WorkingWithFile.task1;

//Подсчёт строк.
//Подсчитай количество строк в файле.

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Task1 {

    public static int countLines(String fileName) throws IOException {
        int lines = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            while (reader.readLine() != null) {
                lines++;
            }
        }
        return lines;
    }

    public static void main(String[] args) {
//        File file = new File("");
//        String fullPath = file.getAbsolutePath();
//        System.out.println("Полный путь до файла: " + fullPath);
        try {
            System.out.println("Количество строк: " + countLines("/Users/igor/Desktop/обучение/study/src/main/java/HW/WorkingWithFile/task1/text.txt"));
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}
