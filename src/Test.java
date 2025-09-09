import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        String text = "Hello World!";

        List<CharCount> list = new ArrayList<>();

        // Duyệt qua từng ký tự trong chuỗi
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            // xét chữ cái hoặc số
            if (Character.isLetterOrDigit(c)) {
                boolean found = false;

                // ktra ký tự này đã có trong list chưa
                for (CharCount cc : list) {
                    if (cc.character == c) {
                        cc.count++;
                        found = true;
                        break;
                    }
                }

                // chưa có thì thêm mới
                if (!found) {
                    list.add(new CharCount(c, 1));
                }
            }
        }

        // Result
        for (CharCount cc : list) {
            System.out.println(cc.character + " : " + cc.count);
        }
    }
}
