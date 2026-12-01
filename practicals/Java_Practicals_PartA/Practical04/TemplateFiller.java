import java.util.regex.*;
public class TemplateFiller {
    public static void main(String[] args) {
        String template = "Dear {name}, order {id} ships {date}.";
        String[] names = {"name", "id"}, values = {"Riya", "A07"};
        Matcher m = Pattern.compile("\\{(\\w+)\\}").matcher(template);
        StringBuffer out = new StringBuffer();
        while (m.find()) {
            String replacement = "[?]";
            for (int i = 0; i < names.length; i++)
                if (names[i].equals(m.group(1))) replacement = values[i];
            m.appendReplacement(out, Matcher.quoteReplacement(replacement));
        }
        m.appendTail(out);
        System.out.println(out);
    }
}
