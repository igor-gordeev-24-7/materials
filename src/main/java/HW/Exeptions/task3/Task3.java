package HW.Exeptions.task3;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Task3 {

    public static String readFile(String fileName) {
        StringBuilder sb = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName, StandardCharsets.UTF_8))) {
            String line = "";
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
        }  catch (FileNotFoundException e) {
            System.err.println("Файл не найден: " + e.getMessage());
        }  catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
        return sb.toString();
    }

    public static void main(String[] args) {
//        File file = new File("");
//        String fullPath = file.getAbsolutePath();
//        System.out.println("Полный путь до файла: " + fullPath);
        System.out.println(readFile("/Users/igor/Desktop/обучение/study/src/main/java/HW/WorkingWithFile/task1/text.txt"));
//        try {
//            System.out.println("Количество строк: " + readFile("/Users/igor/Desktop/обучение/study/src/main/java/HW/WorkingWithFile/task1/text.txt"));
//        } catch (FileNotFoundException e) {
//            System.err.println("Файл не найден: " + e.getMessage());
//        } catch (IOException e) {
//            System.err.println("Ошибка при чтении файла: " + e.getMessage());
//        }
    }
}
