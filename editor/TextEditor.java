package editor;

import java.io.*;

public class TextEditor {
    public static void run(String fileName){
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            FileOutputStream file = new FileOutputStream(fileName);
        } catch(FileNotFoundException e){
            System.out.println("failed to create file");
            return;
        }

        int size = 100;
        int lineCount = 0;
        String[] fileContents;
        try {
            fileContents = new String[size];
            String line = br.readLine();
            if(line.equalsIgnoreCase("--save")){
                try {
                    file.close();
                } catch(IOException e){
                    System.out.println("Failed to close the file");
                }
                return;
            }
        }

        
    }
}