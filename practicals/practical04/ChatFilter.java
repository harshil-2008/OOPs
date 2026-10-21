public class ChatFilter {
    public static void main(String[] args) {
        String[] logs = {
            "10:05 alice Hello there",
            "10:06 bob Hi alice, how are you?",
            "malformed line here",
            "10:08 charlie HELLO everyone!"
        };

        String keyword = "hello";
        StringBuilder report = new StringBuilder();
        int matches = 0;

        for (String line : logs) {
            String[] parts = line.split(" ", 3);
            if (parts.length < 3) {
                continue; // Skip malformed
            }
            String time = parts[0];
            String user = parts[1];
            String message = parts[2];

            if (message.toLowerCase().contains(keyword.toLowerCase())) {
                matches++;
                report.append(time).append(" ").append(user).append(": ").append(message).append("\n");
            }
        }

        System.out.println("Matches: " + matches);
        System.out.print(report.toString());
    }
}
