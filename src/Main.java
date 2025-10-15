import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        String s = "Электронные почты - aizirek.zhanieva@mail.ru, zhanievaizirek@gmail.com";
        Pattern p = Pattern.compile( "\\w+@[a-z]+\\.[A-z]+");
        Matcher m = p.matcher(s);

        while (m.find()) {
            String email = m.group();
            System.out.println(m.group());
        }
    }
}
