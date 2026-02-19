
package BinaryIO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BinaryIODemo {

    public static void main(String[] args) throws IOException {
        FileInputStream in = null;
        FileOutputStream out = null;
        try {
            in = new FileInputStream("C:\\Users\\B-14\\Desktop\\Shovon\\oldImage\\myDoc.docx");
            out = new FileOutputStream("C:\\Users\\B-14\\Desktop\\Shovon\\copyIamge\\myDoc1.docx");
            int c;
            byte[] buffer = new byte[1024];
            int count = 0;
            while ((c = in.read(buffer)) != -1) {
                System.out.println(c + " " + (char) c);
                out.write(buffer, 0, c);
                count++;
            }
            System.out.println("Total count = " + count);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (in != null) {
                in.close();
            }
            if (out != null) {
                out.close();
            }

        }
    }
}
